package timecapsulenotes;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import javax.swing.JOptionPane;

public class TimeCapsuleFrame extends javax.swing.JFrame {
    public TimeCapsuleFrame() {
        initComponents();
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtMessage = new javax.swing.JTextArea();
        jLabel2 = new javax.swing.JLabel();
        txtDate = new javax.swing.JTextField();
        btnSave = new javax.swing.JButton();
        btnShow = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtDisplay = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Enter your message");

        txtMessage.setColumns(20);
        txtMessage.setRows(5);
        jScrollPane1.setViewportView(txtMessage);

        jLabel2.setText("Enter unlock date (yyyy-MM-dd)");

        txtDate.setText("  jTextField1");

        btnSave.setText("Save Note");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnShow.setText("Show Notes");
        btnShow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnShowActionPerformed(evt);
            }
        });

        txtDisplay.setEditable(false);
        txtDisplay.setColumns(20);
        txtDisplay.setRows(5);
        jScrollPane2.setViewportView(txtDisplay);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(86, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(80, 80, 80))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(143, 143, 143)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txtDate, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(btnSave, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 89, Short.MAX_VALUE))
                            .addComponent(btnShow)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(112, 112, 112)
                        .addComponent(jLabel2)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSave)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnShow)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
    String message = txtMessage.getText().trim();   // get the note text
    String dateStr = txtDate.getText().trim();      // get the unlock date

    if (message.isEmpty() || dateStr.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill in both fields!");
        return;
    }

    // Validate date format (yyyy-MM-dd)
    DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE;
    LocalDate unlockDate;
    try {
        unlockDate = LocalDate.parse(dateStr, fmt);
    } catch (DateTimeParseException e) {
        JOptionPane.showMessageDialog(this, "Please enter the date in yyyy-MM-dd format (e.g. 2026-01-01).");
        return;
    }

    // Save as: yyyy-MM-dd - Message
    try (FileWriter writer = new FileWriter("notes.txt", true)) {
        writer.write(unlockDate.toString() + " - " + message + System.lineSeparator());
        JOptionPane.showMessageDialog(this, "Note saved successfully!");
        txtMessage.setText("");
        txtDate.setText("");
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error saving note: " + e.getMessage());
    }
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnShowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnShowActionPerformed
    File file = new File("notes.txt");
    if (!file.exists()) {
        JOptionPane.showMessageDialog(this, "No notes found!");
        return;
    }

    DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE;
    LocalDate today = LocalDate.now();

    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
        txtDisplay.setText("");
        String line;
        boolean anyShown = false;
        while ((line = reader.readLine()) != null) {
            // Expect format: yyyy-MM-dd - message
            int sep = line.indexOf(" - ");
            if (sep == -1) {
                // malformed line — skip or optionally show as locked
                continue;
            }

            String datePart = line.substring(0, sep).trim();
            String messagePart = line.substring(sep + 3).trim();

            try {
                LocalDate unlockDate = LocalDate.parse(datePart, fmt);
                if (!today.isBefore(unlockDate)) { // today >= unlockDate
                    txtDisplay.append("[" + unlockDate.toString() + "] " + messagePart + System.lineSeparator());
                    anyShown = true;
                }
            } catch (DateTimeParseException ex) {
                // malformed date on this line — skip it
                continue;
            }
        }

        if (!anyShown) {
            txtDisplay.setText("No notes are unlocked yet.");
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error reading notes: " + e.getMessage());
    }
    }//GEN-LAST:event_btnShowActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnShow;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField txtDate;
    private javax.swing.JTextArea txtDisplay;
    private javax.swing.JTextArea txtMessage;
    // End of variables declaration//GEN-END:variables
}
