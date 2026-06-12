package org.jhotdraw.draw.figure;

import com.tngtech.jgiven.Stage;
import com.tngtech.jgiven.annotation.ScenarioState;

import java.awt.geom.Point2D;

public class WhenRectangleFigure extends Stage<WhenRectangleFigure> {

    @ScenarioState(resolution = ScenarioState.Resolution.NAME)
    RectangleFigure figure;

    @ScenarioState(resolution = ScenarioState.Resolution.NAME)
    RectangleFigure copy;

    public WhenRectangleFigure bounds_are_set_from_$_$_to_$_$(double ax, double ay, double lx, double ly) {
        figure.setBounds(new Point2D.Double(ax, ay), new Point2D.Double(lx, ly));
        return self();
    }

    public WhenRectangleFigure the_figure_is_copied_via_copy_constructor() {
        copy = new RectangleFigure(figure);
        return self();
    }

    public WhenRectangleFigure the_original_is_then_moved_to(double x, double y) {
        figure.setBounds(new Point2D.Double(x, y), new Point2D.Double(x + 10, y + 10));
        return self();
    }
}
