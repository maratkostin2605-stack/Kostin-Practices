package practice09;

public class EquationSystem {
    private final LinearEquation[] equations;
    private int count;

    public EquationSystem(int maxEquations) {
        this.equations = new LinearEquation[Math.max(1, maxEquations)];
        this.count = 0;
    }

    public boolean addEquation(LinearEquation eq) {
        if (eq == null || count >= equations.length) {
            return false;
        }
        equations[count++] = eq;
        return true;
    }

    public boolean checkSolution(double x, double y) {
        if (count == 0) {
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (!equations[i].isSatisfiedBy(x, y)) {
                return false;
            }
        }
        return true;
    }

    public int getCount() {
        return count;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("EquationSystem{count=").append(count).append(", equations=[");
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            sb.append(equations[i]);
        }
        sb.append("]}");
        return sb.toString();
    }
}
