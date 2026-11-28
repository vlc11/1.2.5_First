public class Main {
    public static class BadCreditHistoryException extends Exception {
        public BadCreditHistoryException() {
            super("Проблемы с банковской историей");
        }
    }

    public static class ProblemWithLawException extends Exception {
        public ProblemWithLawException() {
            super("Проблемы с законом");
        }
    }

    public static class BankClient {
    }

    public interface BankWorker {
        boolean checkClientForCredit(BankClient client)
                throws BadCreditHistoryException, ProblemWithLawException;
    }

    public static boolean getCreditForClient(BankWorker worker, BankClient client) {
        try {
            return worker.checkClientForCredit(client);
        } catch (BadCreditHistoryException e) {
            System.out.println("Проблемы с банковской историей");
            return false;
        } catch (ProblemWithLawException e) {
            return false;
        }
    }

    public static void main(String[] args) {
        BankClient client = new BankClient();

        BankWorker good = c -> true;
        System.out.println(getCreditForClient(good, client));

        BankWorker badHistory = c -> {
            throw new BadCreditHistoryException();
        };
        System.out.println(getCreditForClient(badHistory, client));

        BankWorker law = c -> {
            throw new ProblemWithLawException();
        };
        System.out.println(getCreditForClient(law, client));

    }
}