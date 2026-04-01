import java.util.*;

// ---------------- Transaction ----------------
class Transaction {
    int id;
    double fee;
    String timestamp;

    Transaction(int id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }
}

// ---------------- Client ----------------
class Client {
    String name;
    int riskScore;
    int balance;

    Client(String name, int riskScore, int balance) {
        this.name = name;
        this.riskScore = riskScore;
        this.balance = balance;
    }
}

// ---------------- Trade ----------------
class Trade {
    int id;
    int volume;

    Trade(int id, int volume) {
        this.id = id;
        this.volume = volume;
    }
}

// ---------------- Asset ----------------
class Asset {
    String name;
    double returnRate;
    double volatility;

    Asset(String name, double returnRate, double volatility) {
        this.name = name;
        this.returnRate = returnRate;
        this.volatility = volatility;
    }
}

// ================= MAIN CLASS =================
public class DAA_Practice_All_In_One {

    // ---------------- PROBLEM 1 ----------------
    public static void bubbleSortTransactions(List<Transaction> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    Collections.swap(list, j, j + 1);
                }
            }
        }
    }

    public static void insertionSortTransactions(List<Transaction> list) {
        for (int i = 1; i < list.size(); i++) {
            Transaction key = list.get(i);
            int j = i - 1;

            while (j >= 0 && list.get(j).fee > key.fee) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    // ---------------- PROBLEM 2 ----------------
    public static void bubbleSortClients(List<Client> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).riskScore > list.get(j + 1).riskScore) {
                    Collections.swap(list, j, j + 1);
                }
            }
        }
    }

    public static void insertionSortClientsDesc(List<Client> list) {
        for (int i = 1; i < list.size(); i++) {
            Client key = list.get(i);
            int j = i - 1;

            while (j >= 0 && (list.get(j).riskScore < key.riskScore ||
                    (list.get(j).riskScore == key.riskScore &&
                            list.get(j).balance < key.balance))) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    // ---------------- PROBLEM 3 ----------------
    public static void mergeSortTrades(List<Trade> list) {
        if (list.size() <= 1) return;

        int mid = list.size() / 2;
        List<Trade> left = new ArrayList<>(list.subList(0, mid));
        List<Trade> right = new ArrayList<>(list.subList(mid, list.size()));

        mergeSortTrades(left);
        mergeSortTrades(right);

        mergeTrades(list, left, right);
    }

    private static void mergeTrades(List<Trade> list, List<Trade> left, List<Trade> right) {
        int i = 0, j = 0, k = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).volume <= right.get(j).volume) {
                list.set(k++, left.get(i++));
            } else {
                list.set(k++, right.get(j++));
            }
        }

        while (i < left.size()) list.set(k++, left.get(i++));
        while (j < right.size()) list.set(k++, right.get(j++));
    }

    public static void quickSortTrades(List<Trade> list, int low, int high) {
        if (low < high) {
            int pi = partitionTrades(list, low, high);
            quickSortTrades(list, low, pi - 1);
            quickSortTrades(list, pi + 1, high);
        }
    }

    private static int partitionTrades(List<Trade> list, int low, int high) {
        int pivot = list.get(high).volume;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (list.get(j).volume > pivot) {
                i++;
                Collections.swap(list, i, j);
            }
        }
        Collections.swap(list, i + 1, high);
        return i + 1;
    }

    // ---------------- PROBLEM 4 ----------------
    public static void mergeSortAssets(List<Asset> list) {
        if (list.size() <= 1) return;

        int mid = list.size() / 2;
        List<Asset> left = new ArrayList<>(list.subList(0, mid));
        List<Asset> right = new ArrayList<>(list.subList(mid, list.size()));

        mergeSortAssets(left);
        mergeSortAssets(right);

        mergeAssets(list, left, right);
    }

    private static void mergeAssets(List<Asset> list, List<Asset> left, List<Asset> right) {
        int i = 0, j = 0, k = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).returnRate <= right.get(j).returnRate) {
                list.set(k++, left.get(i++));
            } else {
                list.set(k++, right.get(j++));
            }
        }

        while (i < left.size()) list.set(k++, left.get(i++));
        while (j < right.size()) list.set(k++, right.get(j++));
    }

    // ---------------- PROBLEM 5 ----------------
    public static int linearSearch(String[] arr, String target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(target)) return i;
        }
        return -1;
    }

    public static int binarySearch(String[] arr, String target) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid].equals(target)) return mid;
            else if (arr[mid].compareTo(target) < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    // ---------------- PROBLEM 6 ----------------
    public static int floorBinary(int[] arr, int target) {
        int low = 0, high = arr.length - 1, res = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] <= target) {
                res = arr[mid];
                low = mid + 1;
            } else high = mid - 1;
        }
        return res;
    }

    public static int ceilBinary(int[] arr, int target) {
        int low = 0, high = arr.length - 1, res = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] >= target) {
                res = arr[mid];
                high = mid - 1;
            } else low = mid + 1;
        }
        return res;
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        // -------- Problem 1 --------
        List<Transaction> tx = new ArrayList<>();
        tx.add(new Transaction(1, 10.5, "10:00"));
        tx.add(new Transaction(2, 25.0, "09:30"));
        tx.add(new Transaction(3, 5.0, "10:15"));

        bubbleSortTransactions(tx);
        System.out.println("Transactions sorted by fee:");
        for (Transaction t : tx)
            System.out.println(t.id + " -> " + t.fee);

        // -------- Problem 2 --------
        List<Client> clients = new ArrayList<>();
        clients.add(new Client("A", 20, 1000));
        clients.add(new Client("B", 50, 2000));
        clients.add(new Client("C", 80, 1500));

        insertionSortClientsDesc(clients);
        System.out.println("\nClients sorted by risk DESC:");
        for (Client c : clients)
            System.out.println(c.name + " -> " + c.riskScore);

        // -------- Problem 3 --------
        List<Trade> trades = new ArrayList<>();
        trades.add(new Trade(1, 100));
        trades.add(new Trade(2, 300));
        trades.add(new Trade(3, 500));

        quickSortTrades(trades, 0, trades.size() - 1);
        System.out.println("\nTrades sorted DESC:");
        for (Trade t : trades)
            System.out.println(t.id + " -> " + t.volume);

        // -------- Problem 5 --------
        String[] logs = {"accA", "accB", "accB", "accC"};
        Arrays.sort(logs);
        System.out.println("\nBinary search accB: " + binarySearch(logs, "accB"));

        // -------- Problem 6 --------
        int[] risks = {10, 25, 50, 100};
        System.out.println("\nFloor of 30: " + floorBinary(risks, 30));
        System.out.println("Ceil of 30: " + ceilBinary(risks, 30));
    }
}