package praktika44.dalshe.tretie.chetvertoe;

public class MatrixTest {
    public static void main(String[] args) {
        // Создание матрицы 2x2
        Matrix matrix1 = new Matrix(2, 2);
        matrix1.setValue(0, 0, 1.0);
        matrix1.setValue(0, 1, 2.0);
        matrix1.setValue(1, 0, 3.0);
        matrix1.setValue(1, 1, 4.0);

        // Создание второй матрицы 2x2
        Matrix matrix2 = new Matrix(2, 2);
        matrix2.setValue(0, 0, 5.0);
        matrix2.setValue(0, 1, 6.0);
        matrix2.setValue(1, 0, 7.0);
        matrix2.setValue(1, 1, 8.0);

        // Вывод первых матриц
        System.out.println("Matrix 1:");
        matrix1.print();

        System.out.println("Matrix 2:");
        matrix2.print();
        // Сложение матриц
        Matrix sumMatrix = matrix1.add(matrix2);
        System.out.println("Сумма матриц:");
        sumMatrix.print();

        // Умножение матрицы на число
        double scalar = 2.0;
        Matrix scaledMatrix = matrix1.multiplyByScalar(scalar);
        System.out.println("Матрица после умножения на " + scalar + ":");
        scaledMatrix.print();

        // Умножение матриц (по желанию)
        Matrix productMatrix = matrix1.multiply(matrix2);
        System.out.println("Произведение матриц:");
        productMatrix.print();
    }
}



