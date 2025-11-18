package ExamenUnidad2;

public class InsertionSort {

    public void sort(Product[] arr) {
        int n = arr.length;
       
        for (int i = 1; i < n; i++) {
            Product temp = arr[i]; 
            int j = i - 1; 
           
            while (j >= 0 && arr[j].price > temp.price) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = temp;
        }
    }

    public void printArray(Product[] arr) {
        for (Product product : arr) {
            System.out.println(product);
        }
    }

    public static void main(String[] args) {
        
        Product[] products = {
            new Product("Laptop", 1200),
            new Product("Teclado", 45),
            new Product("Mouse", 25),
            new Product("Monitor", 300),
            new Product("Auriculares", 50),
            new Product("Webcam", 55)
        };

        InsertionSort sorter = new InsertionSort();

        System.out.println("Arreglo original:");
        sorter.printArray(products);
        System.out.println("-----------------------");

        sorter.sort(products);
        System.out.println("Arreglo ordenado por precio:");
        sorter.printArray(products);
        System.out.println("-----------------------");

        System.out.println("Los 3 productos más baratos:");
        for (int i = 0; i < 3; i++) {
            System.out.println(products[i]);
        }
    }
}
