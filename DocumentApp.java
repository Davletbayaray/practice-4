import java.util.Scanner;

interface Document {
    void open();
}

class Report implements Document {
    @Override
    public void open() {
        System.out.println("Отчет (Report) ашылды: Деректер мен графиктер көрсетілуде.");
    }
}

class Resume implements Document {
    @Override
    public void open() {
        System.out.println("Резюме (Resume) ашылды: Кандидаттың тәжірибесі мен дағдылары.");
    }
}

class Letter implements Document {
    @Override
    public void open() {
        System.out.println("Письмо (Letter) ашылды: Ресми хат мәтіні.");
    }
}


class Invoice implements Document {
    @Override
    public void open() {
        System.out.println("Invoice ашылды: Төлем сомасы мен тауарлар тізімі.");
    }
}


abstract class DocumentCreator {
    public abstract Document createDocument();

    public void openDocument() {
        Document doc = createDocument();
        doc.open();
    }
}


class ReportCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Report();
    }
}

class ResumeCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Resume();
    }
}

class LetterCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Letter();
    }
}


class InvoiceCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Invoice();
    }
}


public class DocumentApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DocumentCreator creator = null;

        System.out.println("Құжат түрін таңдаңыз:");
        System.out.println("1 - Report (Отчет)");
        System.out.println("2 - Resume (Резюме)");
        System.out.println("3 - Letter (Письмо)");
        System.out.println("4 - Invoice (Шот-фактура)");

        int choice = scanner.nextInt();


        switch (choice) {
            case 1:
                creator = new ReportCreator();
                break;
            case 2:
                creator = new ResumeCreator();
                break;
            case 3:
                creator = new LetterCreator();
                break;
            case 4:
                creator = new InvoiceCreator();
                break;
            default:
                System.out.println("Қате таңдау!");
                return;
        }


        Document myDoc = creator.createDocument();
        System.out.print("Нәтиже: ");
        myDoc.open();

        scanner.close();
    }
}