package org.jhotdraw.draw.figure;

import com.tngtech.jgiven.Stage;
import com.tngtech.jgiven.annotation.ScenarioState;

import static org.assertj.core.api.Assertions.*;

public class ThenRectangleFigure extends Stage<ThenRectangleFigure> {

    @ScenarioState(resolution = ScenarioState.Resolution.NAME)
    RectangleFigure figure;

    @ScenarioState(resolution = ScenarioState.Resolution.NAME)
    RectangleFigure copy;

    public ThenRectangleFigure the_bounds_width_is(double expected) {
        assertThat(figure.getBounds().width).as("width").isCloseTo(expected, within(1e-9));
        return self();
    }

    public ThenRectangleFigure the_bounds_height_is(double expected) {
        assertThat(figure.getBounds().height).as("height").isCloseTo(expected, within(1e-9));
        return self();
    }

    public ThenRectangleFigure the_bounds_x_is(double expected) {
        assertThat(figure.getBounds().x).as("x").isCloseTo(expected, within(1e-9));
        return self();
    }

    public ThenRectangleFigure the_copy_has_the_same_bounds_as_the_original() {
        assertThat(copy.getBounds().x).as("copy x").isCloseTo(figure.getBounds().x, within(1e-9));
        assertThat(copy.getBounds().y).as("copy y").isCloseTo(figure.getBounds().y, within(1e-9));
        assertThat(copy.getBounds().width).as("copy width").isCloseTo(figure.getBounds().width, within(1e-9));
        assertThat(copy.getBounds().height).as("copy height").isCloseTo(figure.getBounds().height, within(1e-9));
        return self();
    }

    public ThenRectangleFigure the_copy_x_is_still(double expected) {
        assertThat(copy.getBounds().x).as("copy x after original moved").isCloseTo(expected, within(1e-9));
        return self();
    }
}
