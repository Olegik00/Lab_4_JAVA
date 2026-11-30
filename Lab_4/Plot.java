package Lab_4;

class Axes {
    private final String labelX, labelY;
    private final double minX, maxX, minY, maxY;

    public Axes(String labelX, String labelY, double minX, double maxX, double minY, double maxY) {
        this.labelX = labelX;
        this.labelY = labelY;
        this.minX = minX;
        this.maxX = maxX;
        this.minY = minY;
        this.maxY = maxY;
    }

    public void draw() {
        System.out.printf("Оси координат: %s [%.1f .. %.1f], %s [%.1f .. %.1f]%n",
                labelX, minX, maxX, labelY, minY, maxY);
    }
}

class Grid {
    private final double stepX, stepY;
    private final boolean visible;

    public Grid(double stepX, double stepY, boolean visible) {
        this.stepX = stepX;
        this.stepY = stepY;
        this.visible = visible;
    }

    public void draw() {
        System.out.println("Координатная сетка: " + (visible ? "включена (шаг X=" + stepX + ", Y=" + stepY + ")" : "скрыта"));
    }
}

class Curve {
    private final String formula;
    private final String color;

    public Curve(String formula, String color) {
        this.formula = formula;
        this.color = color;
    }

    public String getFormula() { return formula; }

    public void draw() {
        System.out.println("Кривая графика: y(x) = " + formula + " [цвет: " + color + "]");
    }
}

class Legend {
    private final String position;
    private final Curve[] curves;

    public Legend(String position, Curve[] curves) {
        this.position = position;
        this.curves = curves;
    }

    public void draw() {
        System.out.print("Пояснения (легенда, позиция: " + position + "): ");
        for (Curve c : curves) {
            System.out.print("[" + c.getFormula() + "] ");
        }
        System.out.println();
    }
}

public class Plot {
    private final String title;
    private final Axes axes;
    private final Grid grid;
    private final Curve[] curves;
    private final Legend legend;

    public Plot(String title, Axes axes, Grid grid, Curve[] curves, Legend legend) {
        this.title = title;
        this.axes = axes;
        this.grid = grid;
        this.curves = curves;
        this.legend = legend;
    }

    public void draw() {
        System.out.println("=== Отрисовка графика: " + title + " ===");
        axes.draw();
        grid.draw();
        for (Curve c : curves) {
            c.draw();
        }
        legend.draw();
        System.out.println("======================================");
    }
}
