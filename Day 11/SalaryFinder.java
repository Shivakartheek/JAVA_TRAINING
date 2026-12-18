class SalaryFinder {
    double findMax(double[] salaries) {
        double max = salaries[0]; // Assume the first salary is the highest
        
        for (int i = 1; i < salaries.length; i++) {
            if (salaries[i] > max) {
                max = salaries[i]; // Update max if a higher salary is found
            }
        }
        return max;
    }

    public static void main(String[] args) {
        SalaryFinder finder = new SalaryFinder();
        double[] salaries = {45000.50, 78000.00, 62500.75, 95000.00, 54000.00};
        double highest = finder.findMax(salaries);
        System.out.println("Highest Salary: " + highest);
    }
}
