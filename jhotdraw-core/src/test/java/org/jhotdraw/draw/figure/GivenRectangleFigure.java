package org.jhotdraw.draw.figure;

import com.tngtech.jgiven.Stage;
import com.tngtech.jgiven.annotation.ScenarioState;

public class GivenRectangleFigure extends Stage<GivenRectangleFigure> {

    @ScenarioState(resolution = ScenarioState.Resolution.NAME)
    RectangleFigure figure;

    public GivenRectangleFigure a_default_rectangle_figure() {
        figure = new RectangleFigure();
        return self();
    }

    public GivenRectangleFigure a_rectangle_figure_at_$_$_with_size_$_$(double x, double y, double w, double h) {
        figure = new RectangleFigure(x, y, w, h);
        return self();
    }
}
