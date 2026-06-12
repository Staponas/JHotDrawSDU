package org.jhotdraw.draw.figure;

import com.tngtech.jgiven.junit.ScenarioTest;
import org.junit.Test;

/**
 * BDD scenarios for the RectangleFigure using JGiven + AssertJ.
 *
 * User Story: "As a diagram author, I want to create and manipulate rectangle
 * figures so that I can build structured diagrams with precisely sized shapes."
 */
public class RectangleFigureScenarioTest
        extends ScenarioTest<GivenRectangleFigure, WhenRectangleFigure, ThenRectangleFigure> {

    @Test
    public void setting_bounds_gives_the_correct_width_and_height() {
        given().a_default_rectangle_figure();
        when().bounds_are_set_from_$_$_to_$_$(10.0, 10.0, 20.0, 30.0);
        then().the_bounds_width_is(10.0).and().the_bounds_height_is(20.0);
    }

    @Test
    public void setting_bounds_with_reversed_anchor_and_lead_still_gives_positive_dimensions() {
        given().a_default_rectangle_figure();
        when().bounds_are_set_from_$_$_to_$_$(20.0, 30.0, 10.0, 10.0);
        then().the_bounds_width_is(10.0).and().the_bounds_height_is(20.0);
    }

    @Test
    public void setting_bounds_places_origin_at_the_top_left_corner() {
        given().a_default_rectangle_figure();
        when().bounds_are_set_from_$_$_to_$_$(30.0, 40.0, 50.0, 60.0);
        then().the_bounds_x_is(30.0);
    }

    @Test
    public void copy_constructor_produces_a_figure_with_the_same_bounds() {
        given().a_rectangle_figure_at_$_$_with_size_$_$(5.0, 5.0, 40.0, 30.0);
        when().the_figure_is_copied_via_copy_constructor();
        then().the_copy_has_the_same_bounds_as_the_original();
    }

    @Test
    public void copy_constructor_produces_an_independent_copy() {
        given().a_rectangle_figure_at_$_$_with_size_$_$(5.0, 5.0, 40.0, 30.0);
        when().the_figure_is_copied_via_copy_constructor()
              .and().the_original_is_then_moved_to(999.0, 999.0);
        then().the_copy_x_is_still(5.0);
    }
}
