package org.jhotdraw.draw;

import com.tngtech.jgiven.junit.ScenarioTest;
import org.junit.Test;

/**
 * BDD scenarios for the Grid Constrainer feature using JGiven + AssertJ.
 *
 * User Story: "As a diagram author, I want drawing tools and handles to snap
 * to a configurable grid so that I can place figures precisely and consistently
 * without manual alignment."
 */
public class GridConstrainerScenarioTest
        extends ScenarioTest<GivenGridConstrainer, WhenGridConstrainer, ThenGridConstrainer> {

    @Test
    public void a_point_near_a_grid_intersection_snaps_to_the_nearest_one() {
        given().a_grid_constrainer_with_cell_size(10, 10);
        when().a_point_at(13.0, 17.0).is_constrained();
        then().the_point_is_at(10.0, 20.0);
    }

    @Test
    public void a_point_already_on_a_grid_intersection_remains_unchanged() {
        given().a_grid_constrainer_with_cell_size(10, 10);
        when().a_point_at(30.0, 50.0).is_constrained();
        then().the_point_is_at(30.0, 50.0);
    }

    @Test
    public void a_point_in_the_negative_quadrant_snaps_to_a_negative_grid_intersection() {
        given().a_grid_constrainer_with_cell_size(10, 10);
        when().a_point_at(-2.0, -8.0).is_constrained();
        then().the_point_is_at(0.0, -10.0);
    }

    @Test
    public void when_rotation_step_is_zero_no_angle_snapping_occurs() {
        given().a_grid_constrainer_with_theta(0.0);
        when().an_angle_of_$_radians(1.234).is_constrained();
        then().the_angle_is_unchanged();
    }

    @Test
    public void constraining_a_rectangle_preserves_its_width_and_height() {
        given().a_grid_constrainer_with_cell_size(10, 10);
        when().a_rectangle_at_$_$_with_size_$_$(13.0, 17.0, 50.0, 40.0).is_constrained();
        then().the_rectangle_size_is_still(50.0, 40.0);
    }
}
