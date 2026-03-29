package com.mycompany.decoratorpractice;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ItemListener;

public class OrderApp extends JFrame {
    private JCheckBox fireSauceCheck;
    private JCheckBox doubleTofuCheck;
    private JCheckBox snowBerriesCheck;
    private JCheckBox flatbreadCheck;
    private JTextArea historyArea;
    private JLabel totalPriceLabel;
    
    private List<JCheckBox> allCheckBoxes;
    
    public OrderApp() {
        setTitle("Трактир «Гарцующая кобыла»");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setLocationRelativeTo(null);
        
        // Панель модификаторов
        JPanel modifiersPanel = new JPanel(new GridLayout(4, 1));
        modifiersPanel.setBorder(BorderFactory.createTitledBorder("Модификаторы (не более трёх)"));
        
        fireSauceCheck = new JCheckBox("Огненный соус (+10 септимов)");
        doubleTofuCheck = new JCheckBox("Двойная порция копчёного тофу (+20 септимов)");
        snowBerriesCheck = new JCheckBox("Снежные ягоды (+6 септимов)");
        flatbreadCheck = new JCheckBox("Нордская лепёшка (+7)");
        
        modifiersPanel.add(fireSauceCheck);
        modifiersPanel.add(doubleTofuCheck);
        modifiersPanel.add(snowBerriesCheck);
        modifiersPanel.add(flatbreadCheck);
        
        allCheckBoxes = List.of(fireSauceCheck, doubleTofuCheck, snowBerriesCheck, flatbreadCheck);
        
        // Слушатель для ограничения 3 модификаторов и обновления цены
        ItemListener itemListener = e -> {
            updateCheckboxesState();
            updateCurrentPrice();
        };
        for (JCheckBox cb : allCheckBoxes) {
            cb.addItemListener(itemListener);
        }
        
        // Панель кнопки и цены
        JPanel bottomPanel = new JPanel(new BorderLayout());
        JButton orderButton = new JButton("Оформить заказ");
        orderButton.addActionListener(e -> placeOrder());
        totalPriceLabel = new JLabel("Текущая стоимость: 50 септимов");
        totalPriceLabel.setHorizontalAlignment(SwingConstants.CENTER);
        bottomPanel.add(orderButton, BorderLayout.CENTER);
        bottomPanel.add(totalPriceLabel, BorderLayout.SOUTH);
        
        // Свиток заказов (история)
        historyArea = new JTextArea(15, 40);
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(historyArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Свиток заказов"));
        
        // Сборка окна
        setLayout(new BorderLayout());
        add(modifiersPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
        
        updateCurrentPrice();
    }
    
    // Блокировка/разблокировка чекбоксов при 3 выбранных
    private void updateCheckboxesState() {
        long selectedCount = allCheckBoxes.stream().filter(JCheckBox::isSelected).count();
        boolean limitReached = selectedCount >= 3;
        for (JCheckBox cb : allCheckBoxes) {
            if (!cb.isSelected()) {
                cb.setEnabled(!limitReached);
            }
        }
    }
    
    // Обновление отображаемой цены (без сохранения заказа)
    private void updateCurrentPrice() {
        Dish current = new Stew();
        if (fireSauceCheck.isSelected()) current = new FireSauce(current);
        if (doubleTofuCheck.isSelected()) current = new DoubleTofu(current);
        if (snowBerriesCheck.isSelected()) current = new SnowBerries(current);
        if (flatbreadCheck.isSelected()) current = new Flatbread(current);
        totalPriceLabel.setText("Текущая стоимость: " + current.getCost() + " септимов");
    }
    
    // Оформление заказа и добавление в историю
    private void placeOrder() {
        long selectedCount = allCheckBoxes.stream().filter(JCheckBox::isSelected).count();
        if (selectedCount > 3) {
            JOptionPane.showMessageDialog(this, "Нельзя выбрать больше трёх добавок! Миска не резиновая.", 
                                          "Ошибка", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Собираем блюдо
        Dish order = new Stew();
        if (fireSauceCheck.isSelected()) order = new FireSauce(order);
        if (doubleTofuCheck.isSelected()) order = new DoubleTofu(order);
        if (snowBerriesCheck.isSelected()) order = new SnowBerries(order);
        if (flatbreadCheck.isSelected()) order = new Flatbread(order);
        
        // Добавляем блюдо в историю
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        String historyLine = String.format("[%s] %s → цена: %d септимов", 
                                          time, order.getDescription(), order.getCost());
        historyArea.append(historyLine + "\n");
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new OrderApp().setVisible(true));
    }
}