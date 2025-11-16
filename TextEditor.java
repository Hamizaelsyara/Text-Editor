import java.util.Scanner;
import java.util.Stack;

public class TextEditor {

    private static String text = "";
    private static Stack<String> undoStack = new Stack<>();
    private static Stack<String> redoStack = new Stack<>();

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("\n=== TEXT EDITOR ===");
            System.out.println("1. Show (Tampilkan teks)");
            System.out.println("2. Write (Tambah teks)");
            System.out.println("3. Undo (Kembalikan teks sebelumnya)");
            System.out.println("4. Redo (Pulihkan teks setelah undo)");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                case 1: // Show
                    System.out.println("\n--- Isi Text Editor ---");
                    if (text.isEmpty()) {
                        System.out.println("(kosong)");
                    } else {
                        System.out.println(text);
                    }
                    break;

                case 2: // Write
                    System.out.print("Masukkan teks: ");
                    String newText = input.nextLine();

                    undoStack.push(text);
                    redoStack.clear();      
                    text += newText;        
                    System.out.println("Teks berhasil ditambahkan!");
                    break;

                case 3: // Undo
                    if (!undoStack.isEmpty()) {
                        redoStack.push(text);
                        text = undoStack.pop();
                        System.out.println("Undo berhasil.");
                    } else {
                        System.out.println("Tidak ada yang bisa di-undo.");
                    }
                    break;

                case 4: // Redo
                    if (!redoStack.isEmpty()) {
                        undoStack.push(text);
                        text = redoStack.pop();
                        System.out.println("Redo berhasil.");
                    } else {
                        System.out.println("Tidak ada yang bisa di-redo.");
                    }
                    break;

                case 5:
                    System.out.println("Keluar...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilih != 5);

        input.close();
    }
}
