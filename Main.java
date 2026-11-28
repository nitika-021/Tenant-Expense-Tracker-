
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) {

        JFrame f = new JFrame("RentMate");
        f.setSize(550, 350);
        f.setLayout(new BorderLayout());
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] col = {"Expense", "Amount"};
        DefaultTableModel m = new DefaultTableModel(col, 0);

        File file = new File("expenses.txt");

        try {
            if (file.exists()) {
                Scanner s = new Scanner(file);

                while (s.hasNextLine()) {
                    String[] d = s.nextLine().split(",", 3);

                    if (d.length == 3)
                        m.addRow(new Object[]{d[1], d[2]});
                    else if (d.length == 2)
                        m.addRow(new Object[]{d[0], d[1]});
                }
                s.close();

            } else {
                m.addRow(new Object[]{"Rent", "9000"});
                m.addRow(new Object[]{"Electricity Bill", "2000"});
                m.addRow(new Object[]{"Cylinder", "2000"});
                m.addRow(new Object[]{"Househelp", "1000"});
            }
        } catch (Exception e) {
            System.out.println("Loading Error");
        }

        Runnable save = () -> {
            try {
                FileWriter w = new FileWriter(file);

                for (int i = 0; i < m.getRowCount(); i++)
                    w.write(m.getValueAt(i, 0) + "," +
                            m.getValueAt(i, 1) + "\n");

                w.close();
            } catch (Exception e) {
                System.out.println("Saving Error");
            }
        };

        save.run();
        m.addTableModelListener(e -> save.run());

        JTable t = new JTable(m);
        t.setRowHeight(28);

        JButton add = new JButton("Add Expense");
        JButton del = new JButton("Delete Expense");

        add.addActionListener(e -> {
            String n = JOptionPane.showInputDialog(f, "Expense Name");

            if (n == null || n.trim().isEmpty())
                return;

            String a = JOptionPane.showInputDialog(f, "Amount");

            try {
                int amount = Integer.parseInt(a);

                if (amount > 0)
                    m.addRow(new Object[]{n.trim(), "" + amount});
                else
                    JOptionPane.showMessageDialog(f, "Enter positive amount");

            } catch (Exception ex) {
                if (a != null)
                    JOptionPane.showMessageDialog(f, "Invalid amount");
            }
        });

        del.addActionListener(e -> {
            int r = t.getSelectedRow();

            if (r >= 0)
                m.removeRow(r);
            else
                JOptionPane.showMessageDialog(f, "Select an expense");
        });

        JPanel p = new JPanel();
        p.add(add);
        p.add(del);

        f.add(new JLabel("RENTMATE - EXPENSE TRACKER", JLabel.CENTER), BorderLayout.NORTH);
        f.add(new JScrollPane(t), BorderLayout.CENTER);
        f.add(p, BorderLayout.SOUTH);

        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
