package org.jhotdraw.draw;

import com.tngtech.jgiven.Stage;
import com.tngtech.jgiven.annotation.ProvidedScenarioState;

public class GivenGridConstrainer extends Stage<GivenGridConstrainer> {

    @ProvidedScenarioState
    GridConstrainer constrainer;

    public GivenGridConstrainer a_grid_constrainer_with_cell_size(double width, double height) {
        constrainer = new GridConstrainer(width, height);
        return self();
    }

    public GivenGridConstrainer a_grid_constrainer_with_theta(double theta) {
        constrainer = new GridConstrainer(10, 10, theta, false);
        return self();
    }
}
