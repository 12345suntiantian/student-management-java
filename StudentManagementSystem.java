import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

class Student {
    private String id;
    private String name;
    private int age;
    private String major;

    public Student(String id, String name, int age, String major) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.major = major;
    }

    @Override
    public String toString() {
        return "学号：" + id + "，姓名：" + name + "，年龄：" + age + "，专业：" + major;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setMajor(String major) {
        this.major = major;
    }
}

public class StudentManagementSystem extends JFrame {
    private final List<Student> studentList = new ArrayList<>();
    private JTextField txtId, txtName, txtAge, txtMajor;
    private JTextArea showArea;

    public StudentManagementSystem() {
        setTitle("学生管理系统");
        setSize(520, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.add(new JLabel("学号："));
        txtId = new JTextField();
        inputPanel.add(txtId);

        inputPanel.add(new JLabel("姓名："));
        txtName = new JTextField();
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("年龄："));
        txtAge = new JTextField();
        inputPanel.add(txtAge);

        inputPanel.add(new JLabel("专业："));
        txtMajor = new JTextField();
        inputPanel.add(txtMajor);

        JPanel btnPanel = new JPanel();
        JButton btnAdd = new JButton("添加学生");
        JButton btnShowAll = new JButton("展示全部");
        JButton btnSearch = new JButton("按学号查询");
        JButton btnDelete = new JButton("删除学生");
        JButton btnUpdate = new JButton("修改信息");

        btnPanel.add(btnAdd);
        btnPanel.add(btnShowAll);
        btnPanel.add(btnSearch);
        btnPanel.add(btnDelete);
        btnPanel.add(btnUpdate);

        showArea = new JTextArea();
        showArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(showArea);

        add(inputPanel, BorderLayout.NORTH);
        add(btnPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> {
            try {
                String id = txtId.getText().trim();
                String name = txtName.getText().trim();
                int age = Integer.parseInt(txtAge.getText().trim());
                String major = txtMajor.getText().trim();
                studentList.add(new Student(id, name, age, major));
                JOptionPane.showMessageDialog(null, "添加成功！");
                clearInput();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "输入格式错误！");
            }
        });

        btnShowAll.addActionListener(e -> {
            showArea.setText("");
            for (Student s : studentList) {
                showArea.append(s + "\n");
            }
        });

        btnSearch.addActionListener(e -> {
            String searchId = JOptionPane.showInputDialog("请输入要查找的学号：");
            boolean found = false;
            for (Student s : studentList) {
                if (s.getId().equals(searchId)) {
                    showArea.setText(s.toString());
                    found = true;
                    break;
                }
            }
            if (!found) {
                JOptionPane.showMessageDialog(null, "没有找到该学生");
            }
        });

        btnDelete.addActionListener(e -> {
            String delId = JOptionPane.showInputDialog("输入要删除的学号：");
            studentList.removeIf(s -> s.getId().equals(delId));
            JOptionPane.showMessageDialog(null, "删除完成");
        });

        btnUpdate.addActionListener(e -> {
            String editId = JOptionPane.showInputDialog("输入要修改的学号：");
            for (Student s : studentList) {
                if (s.getId().equals(editId)) {
                    String newName = JOptionPane.showInputDialog("新姓名：");
                    String newAgeStr = JOptionPane.showInputDialog("新年龄：");
                    String newMajor = JOptionPane.showInputDialog("新专业：");
                    s.setName(newName);
                    s.setAge(Integer.parseInt(newAgeStr));
                    s.setMajor(newMajor);
                    JOptionPane.showMessageDialog(null, "修改成功");
                    return;
                }
            }
            JOptionPane.showMessageDialog(null, "未找到该学生");
        });
    }

    private void clearInput() {
        txtId.setText("");
        txtName.setText("");
        txtAge.setText("");
        txtMajor.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentManagementSystem().setVisible(true);
        });
    }
}