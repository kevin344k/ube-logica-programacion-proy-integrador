package com.ube.proyintegrador.ui;

import com.ube.proyintegrador.dao.PlcReadingDAO;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class PlcDashboardFrame extends JFrame {
    public PlcDashboardFrame() {
        setTitle("Panel de métricas PLC emulado");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        PlcReadingDAO dao = new PlcReadingDAO();
        Map<String, Integer> counts = dao.countByStatus();

        JLabel title = new JLabel("Resumen de lecturas PLC por estado", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(title);

        panel.add(new JLabel(" "));

        if (counts.isEmpty()) {
            panel.add(new JLabel("No hay datos disponibles"));
        } else {
            counts.forEach((status, total) -> {
                panel.add(new JLabel(status + ": " + total + " lecturas"));
            });
        }

        panel.add(new JLabel(" "));
        JLabel note = new JLabel("(Para gráficas avanzadas, instala Maven)");
        note.setFont(new Font("Arial", Font.ITALIC, 11));
        panel.add(note);

        add(panel);
    }
}
