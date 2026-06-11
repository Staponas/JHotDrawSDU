package org.jhotdraw.draw;

import com.tngtech.jgiven.Stage;
import com.tngtech.jgiven.annotation.ExpectedScenarioState;
import com.tngtech.jgiven.annotation.ProvidedScenarioState;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class WhenGridConstrainer extends Stage<WhenGridConstrainer> {

    @ExpectedScenarioState
    GridConstrainer constrainer;

    @ProvidedScenarioState
    Point2D.Double point;

    @ProvidedScenarioState
    double constrainedAngle;

    @ProvidedScenarioState
    double originalAngle;

    @ProvidedScenarioState
    Rectangle2D.Double rectangle;

    public WhenGridConstrainer a_point_at(double x, double y) {
        point = new Point2D.Double(x, y);
        return self();
    }

    public WhenGridConstrainer a_rectangle_at_$_$_with_size_$_$(double x, double y, double w, double h) {
        rectangle = new Rectangle2D.Double(x, y, w, h);
        return self();
    }

    public WhenGridConstrainer an_angle_of_$_radians(double radians) {
        originalAngle = radians;
        return self();
    }

    public WhenGridConstrainer is_constrained() {
        if (point != null) {
            constrainer.constrainPoint(point);
        } else if (rectangle != null) {
            constrainer.constrainRectangle(rectangle);
        } else {
            constrainedAngle = constrainer.constrainAngle(originalAngle);
        }
        return self();
    }
}
