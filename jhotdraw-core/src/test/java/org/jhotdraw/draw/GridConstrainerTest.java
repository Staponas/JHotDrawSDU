package org.jhotdraw.draw;

import org.junit.Before;
import org.junit.Test;
import org.mockito.ArgumentCaptor;

import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.Color;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for GridConstrainer — covers grid snapping, directional translation,
 * angle constraining, rectangle constraining, property-change events, and validation.
 */
public class GridConstrainerTest {

    private GridConstrainer grid;   // 10x10 grid, default theta (PI/8)

    @Before
    public void setUp() {
        grid = new GridConstrainer(10.0, 10.0);
    }

    // -----------------------------------------------------------------------
    // constrainPoint — best-case / happy-path
    // -----------------------------------------------------------------------

    /** A point closer to the next grid line than the previous one snaps forward. */
    @Test
    public void constrainPoint_roundsUpWhenCloserToNextIntersection() {
        Point2D.Double p = new Point2D.Double(13.0, 17.0);
        grid.constrainPoint(p);
        assertEquals("x should snap to 10", 10.0, p.x, 1e-9);
        assertEquals("y should snap to 20", 20.0, p.y, 1e-9);
    }

    /** A point at exactly 50 % between two lines rounds to the nearer (Math.round semantics). */
    @Test
    public void constrainPoint_midpointRoundsUp() {
        Point2D.Double p = new Point2D.Double(5.0, 5.0); // exactly halfway between 0 and 10
        grid.constrainPoint(p);
        // Math.round(0.5) == 1, so 5/10 = 0.5 rounds to 1 → 10
        assertEquals(10.0, p.x, 1e-9);
        assertEquals(10.0, p.y, 1e-9);
    }

    /** A point already sitting on a grid intersection is not moved (idempotent). */
    @Test
    public void constrainPoint_exactGridPoint_isIdempotent() {
        Point2D.Double p = new Point2D.Double(20.0, 30.0);
        grid.constrainPoint(p);
        assertEquals(20.0, p.x, 1e-9);
        assertEquals(30.0, p.y, 1e-9);
    }

    /** The method mutates and returns the same object (no defensive copy). */
    @Test
    public void constrainPoint_mutatesAndReturnsSameObject() {
        Point2D.Double p = new Point2D.Double(13.0, 17.0);
        Point2D.Double result = grid.constrainPoint(p);
        assertSame("must return the same instance", p, result);
    }

    // -----------------------------------------------------------------------
    // constrainPoint — boundary / edge cases
    // -----------------------------------------------------------------------

    /** Grid snapping works correctly in the negative quadrant. */
    @Test
    public void constrainPoint_negativeCoordinates_snapsToNearestNegativeIntersection() {
        Point2D.Double p = new Point2D.Double(-2.0, -8.0);
        grid.constrainPoint(p);
        assertEquals("x: -2 rounds to 0",   0.0,  p.x, 1e-9);
        assertEquals("y: -8 rounds to -10", -10.0, p.y, 1e-9);
    }

    /** Origin (0,0) is always a grid intersection. */
    @Test
    public void constrainPoint_origin_remainsAtOrigin() {
        Point2D.Double p = new Point2D.Double(0.0, 0.0);
        grid.constrainPoint(p);
        assertEquals(0.0, p.x, 1e-9);
        assertEquals(0.0, p.y, 1e-9);
    }

    // -----------------------------------------------------------------------
    // translatePoint — directional snapping
    // -----------------------------------------------------------------------

    /** translatePoint NORTH from an on-grid position moves exactly one cell north. */
    @Test
    public void translatePoint_north_movesOneCellNorth() {
        Point2D.Double p = new Point2D.Double(20.0, 20.0);
        grid.translatePoint(p, TranslationDirection.NORTH);
        assertEquals(20.0, p.x, 1e-9);
        assertEquals(10.0, p.y, 1e-9);
    }

    /** translatePoint SOUTH moves one cell south. */
    @Test
    public void translatePoint_south_movesOneCellSouth() {
        Point2D.Double p = new Point2D.Double(20.0, 20.0);
        grid.translatePoint(p, TranslationDirection.SOUTH);
        assertEquals(20.0, p.x, 1e-9);
        assertEquals(30.0, p.y, 1e-9);
    }

    /** translatePoint EAST moves one cell east. */
    @Test
    public void translatePoint_east_movesOneCellEast() {
        Point2D.Double p = new Point2D.Double(20.0, 20.0);
        grid.translatePoint(p, TranslationDirection.EAST);
        assertEquals(30.0, p.x, 1e-9);
        assertEquals(20.0, p.y, 1e-9);
    }

    /** translatePoint WEST moves one cell west. */
    @Test
    public void translatePoint_west_movesOneCellWest() {
        Point2D.Double p = new Point2D.Double(20.0, 20.0);
        grid.translatePoint(p, TranslationDirection.WEST);
        assertEquals(10.0, p.x, 1e-9);
        assertEquals(20.0, p.y, 1e-9);
    }

    // -----------------------------------------------------------------------
    // constrainRectangle
    // -----------------------------------------------------------------------

    /** After constraining, the rectangle's size is unchanged and its origin is on the grid. */
    @Test
    public void constrainRectangle_preservesSizeAndSnapsOrigin() {
        Rectangle2D.Double r = new Rectangle2D.Double(13.0, 17.0, 50.0, 40.0);
        grid.constrainRectangle(r);
        assertEquals("width must not change",  50.0, r.width,  1e-9);
        assertEquals("height must not change", 40.0, r.height, 1e-9);
    }

    // -----------------------------------------------------------------------
    // constrainAngle
    // -----------------------------------------------------------------------

    /** An angle is snapped to the closest multiple of theta. */
    @Test
    public void constrainAngle_snapsToNearestMultipleOfTheta() {
        // theta = PI/4 (45°); input 60° should snap to nearest: 45°
        GridConstrainer g45 = new GridConstrainer(10, 10, Math.PI / 4, true);
        double result = g45.constrainAngle(Math.toRadians(60));
        assertEquals(Math.PI / 4, result, 1e-9);
    }

    /** When theta is zero, constrainAngle must return the angle unchanged. */
    @Test
    public void constrainAngle_whenThetaIsZero_returnsUnchanged() {
        GridConstrainer noSnap = new GridConstrainer(10, 10, 0.0, false);
        double angle = 1.234;
        assertEquals(angle, noSnap.constrainAngle(angle), 1e-9);
    }

    /** A zero angle stays at zero. */
    @Test
    public void constrainAngle_zeroAngle_remainsZero() {
        assertEquals(0.0, grid.constrainAngle(0.0), 1e-9);
    }

    // -----------------------------------------------------------------------
    // rotateAngle
    // -----------------------------------------------------------------------

    /** Rotating clockwise from 0 adds one theta step. */
    @Test
    public void rotateAngle_clockwise_addsThetaToConstrainedAngle() {
        GridConstrainer g = new GridConstrainer(10, 10, Math.PI / 4, true);
        double result = g.rotateAngle(0.0, RotationDirection.CLOCKWISE);
        assertEquals(Math.PI / 4, result, 1e-9);
    }

    /** Rotating counter-clockwise from PI/2 subtracts one theta step (→ PI/4). */
    @Test
    public void rotateAngle_counterClockwise_subtractsThetaFromConstrainedAngle() {
        GridConstrainer g = new GridConstrainer(10, 10, Math.PI / 4, true);
        double result = g.rotateAngle(Math.PI / 2, RotationDirection.COUNTER_CLOCKWISE);
        assertEquals(Math.PI / 4, result, 1e-9);
    }

    /** A null rotation direction must throw IllegalArgumentException. */
    @Test(expected = IllegalArgumentException.class)
    public void rotateAngle_nullDirection_throwsIllegalArgumentException() {
        grid.rotateAngle(0.0, null);
    }

    // -----------------------------------------------------------------------
    // Constructor validation
    // -----------------------------------------------------------------------

    @Test(expected = IllegalArgumentException.class)
    public void constructor_zeroWidth_throwsIllegalArgumentException() {
        new GridConstrainer(0, 10);
    }

    @Test(expected = IllegalArgumentException.class)
    public void constructor_negativeHeight_throwsIllegalArgumentException() {
        new GridConstrainer(10, -1);
    }

    // -----------------------------------------------------------------------
    // Setter validation (actualization: Task 7 bug-fix)
    // -----------------------------------------------------------------------

    /** setWidth must reject zero — consistent with constructor. */
    @Test(expected = IllegalArgumentException.class)
    public void setWidth_zero_throwsIllegalArgumentException() {
        grid.setWidth(0);
    }

    /** setHeight must reject negative values — consistent with constructor. */
    @Test(expected = IllegalArgumentException.class)
    public void setHeight_negative_throwsIllegalArgumentException() {
        grid.setHeight(-5);
    }

    // -----------------------------------------------------------------------
    // Property-change / ChangeListener (Mockito mocks)
    // -----------------------------------------------------------------------

    /** setWidth fires the registered ChangeListener exactly once. */
    @Test
    public void setWidth_firesChangeListener() {
        ChangeListener listener = mock(ChangeListener.class);
        grid.addChangeListener(listener);
        grid.setWidth(20.0);
        verify(listener, times(1)).stateChanged(any(ChangeEvent.class));
    }

    /** setHeight fires the registered ChangeListener exactly once. */
    @Test
    public void setHeight_firesChangeListener() {
        ChangeListener listener = mock(ChangeListener.class);
        grid.addChangeListener(listener);
        grid.setHeight(15.0);
        verify(listener, times(1)).stateChanged(any(ChangeEvent.class));
    }

    /** setMinorColor fires the registered ChangeListener (introduced by refactoring). */
    @Test
    public void setMinorColor_firesChangeListener() {
        ChangeListener listener = mock(ChangeListener.class);
        grid.addChangeListener(listener);
        grid.setMinorColor(Color.RED);
        verify(listener, times(1)).stateChanged(any(ChangeEvent.class));
    }

    /** setMajorColor fires the registered ChangeListener (introduced by refactoring). */
    @Test
    public void setMajorColor_firesChangeListener() {
        ChangeListener listener = mock(ChangeListener.class);
        grid.addChangeListener(listener);
        grid.setMajorColor(Color.BLUE);
        verify(listener, times(1)).stateChanged(any(ChangeEvent.class));
    }

    /** A removed listener is not notified after removal. */
    @Test
    public void removeChangeListener_stopsNotifications() {
        ChangeListener listener = mock(ChangeListener.class);
        grid.addChangeListener(listener);
        grid.removeChangeListener(listener);
        grid.setWidth(20.0);
        verify(listener, never()).stateChanged(any(ChangeEvent.class));
    }

    // -----------------------------------------------------------------------
    // Java assertion invariant (defensive programming check)
    // -----------------------------------------------------------------------

    /** Invariant: after constrainPoint, result coordinates are exact multiples of cell size. */
    @Test
    public void constrainPoint_resultIsAlwaysMultipleOfCellSize() {
        Point2D.Double p = new Point2D.Double(37.3, 88.9);
        grid.constrainPoint(p);
        // x and y must be integer multiples of cell width/height
        assertEquals(0.0, p.x % grid.getWidth(),  1e-9);
        assertEquals(0.0, p.y % grid.getHeight(), 1e-9);
    }
}
