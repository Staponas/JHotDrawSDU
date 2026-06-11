package org.jhotdraw.draw;

import com.tngtech.jgiven.Stage;
import com.tngtech.jgiven.annotation.ExpectedScenarioState;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

import static org.assertj.core.api.Assertions.*;

public class ThenGridConstrainer extends Stage<ThenGridConstrainer> {

    @ExpectedScenarioState
    Point2D.Double point;

    @ExpectedScenarioState
    double constrainedAngle;

    @ExpectedScenarioState
    double originalAngle;

    @ExpectedScenarioState
    Rectangle2D.Double rectangle;

    public ThenGridConstrainer the_point_is_at(double expectedX, double expectedY) {
        assertThat(point.x).as("point.x").isCloseTo(expectedX, within(1e-9));
        assertThat(point.y).as("point.y").isCloseTo(expectedY, within(1e-9));
        return self();
    }

    public ThenGridConstrainer the_angle_is_unchanged() {
        assertThat(constrainedAngle).as("constrained angle").isCloseTo(originalAngle, within(1e-9));
        return self();
    }

    public ThenGridConstrainer the_rectangle_size_is_still(double expectedWidth, double expectedHeight) {
        assertThat(rectangle.width).as("width").isCloseTo(expectedWidth, within(1e-9));
        assertThat(rectangle.height).as("height").isCloseTo(expectedHeight, within(1e-9));
        return self();
    }
}
