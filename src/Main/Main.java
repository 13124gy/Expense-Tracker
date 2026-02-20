package Main;
import mode1.Record;
import ExpenseService.ExpenseService;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ExpenseService service = new ExpenseService();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n===个人记账本 ===");
            System.out.println("1.添加收入");
            System.out.println("2.添加支出");
            System.out.println("3.查看所有记录");
            System.out.println("4.按月统计收支");
            System.out.println("5.退出");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addIncome();
                    break;
                case 2:
                    addExpense();
                    break;
                case 3:
                    listAllRecords();
                    break;
                case 4:
                    showMonthlySummary();
                    break;
                case 5:
                    running = false;
                    System.out.println("再见！");
                    break;
                default:
                    System.out.println("无效选项，请重新选择");

            }
        }
    }

    private static void addIncome() {
        System.out.println("输入日期：");
        LocalDate date = LocalDate.parse(scanner.nextLine());
        System.out.println("输入类别：");
        String category = scanner.nextLine();
        System.out.println("输入金额：");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("输入备注：");
        String note = scanner.nextLine();
        service.addRecord(new Record(date, category, amount, note));
        System.out.println("收入已经添加");
    }

    private static void addExpense() {
        System.out.print("输入日期 (yyyy-mm-dd): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());
        System.out.print("输入类别 (如餐饮、交通): ");
        String category = scanner.nextLine();
        System.out.print("输入金额: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("输入备注: ");
        String note = scanner.nextLine();
        service.addRecord(new Record(date, category, -Math.abs(amount), note));
        System.out.println("支出已添加");
    }

    private static void listAllRecords() {
        List<Record> list = service.getRecords();
        if (list.isEmpty()) {
            System.out.println("暂无记录");
        } else {
            for (Record r : list) {
                System.out.println(r);
            }
        }
    }

    private static void showMonthlySummary() {
        System.out.print("输入年份: ");
        int year = scanner.nextInt();
        System.out.print("输入月份: ");
        int month = scanner.nextInt();
        scanner.nextLine();
        Map<String, Double> summary = service.getMonthlySummary(year, month);
        System.out.println("收入: " + summary.get("income"));
        System.out.println("支出: " + summary.get("expense"));
        System.out.println("结余: " + summary.get("balance"));
    }
}