/*
 * Sample demonstrating the GridConstrainer feature: visible grid + snap-to-grid.
 */
package org.jhotdraw.samples.mini;

import org.jhotdraw.draw.figure.RectangleFigure;
import org.jhotdraw.gui.action.ButtonFactory;
import java.awt.*;
import java.util.HashMap;
import javax.swing.*;
import org.jhotdraw.draw.*;
import static org.jhotdraw.draw.AttributeKeys.*;
import org.jhotdraw.draw.tool.CreationTool;
import org.jhotdraw.util.ResourceBundleUtil;

/**
 * Demonstrates the GridConstrainer: figures snap to a visible 20x20 grid.
 * Use the toolbar to switch between the selection tool and rectangle creation.
 * Toggle the grid on/off with the "Grid" checkbox.
 */
public class GridConstrainerSample {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DefaultDrawingView view = new DefaultDrawingView();

            // Replace the default 8x8 grid with a clearly visible 20x20 one
            GridConstrainer grid = new GridConstrainer(20, 20);
            view.setVisibleConstrainer(grid);
            view.setConstrainerVisible(true);

            DefaultDrawing drawing = new DefaultDrawing();
            view.setDrawing(drawing);

            DrawingEditor editor = new DefaultDrawingEditor();
            editor.add(view);

            // Toolbar
            ResourceBundleUtil labels = ResourceBundleUtil.getBundle("org.jhotdraw.draw.Labels");
            JToolBar tb = new JToolBar();
            ButtonFactory.addSelectionToolTo(tb, editor);
            HashMap<AttributeKey<?>, Object> attrs = new HashMap<>();
            FILL_COLOR.put(attrs, new Color(0x88AACCFF, true));
            ButtonFactory.addToolTo(tb, editor,
                    new CreationTool(new RectangleFigure(), attrs),
                    "edit.createRectangle", labels);
            tb.setOrientation(JToolBar.VERTICAL);

            // Grid toggle checkbox
            JCheckBox gridToggle = new JCheckBox("Grid", true);
            gridToggle.addActionListener(e -> view.setConstrainerVisible(gridToggle.isSelected()));

            JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
            controls.add(gridToggle);

            JFrame f = new JFrame("GridConstrainer Demo — figures snap to 20×20 grid");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setSize(640, 480);
            f.getContentPane().add(tb, BorderLayout.WEST);
            f.getContentPane().add(new JScrollPane(view.getComponent()), BorderLayout.CENTER);
            f.getContentPane().add(controls, BorderLayout.SOUTH);
            f.setVisible(true);
        });
    }
}
