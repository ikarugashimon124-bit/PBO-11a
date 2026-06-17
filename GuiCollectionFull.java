/*
 * PBO13 – Praktikum 11A
 * Proyek 4: Berlatih menyimpan ke dan mengambil dari: List, Set, dan Map  ← PENUGASAN
 */

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.swing.DefaultListModel;

/**
 * Karakteristik Collection:
 *  List  – boleh duplikat, urutan terjaga, akses via index
 *  Set   – duplikat otomatis dihapus, tidak ada index
 *  Map   – pasangan key-value, key unik, akses cepat via key
 *
 * @author mahasiswa
 */
public class GuiCollectionFull extends javax.swing.JFrame {

    // ── Collections ───────────────────────────────────────────────────
    DefaultListModel<String> dlm;
    List<String>         listItems = new ArrayList<>();
    Set<String>          setItems  = new LinkedHashSet<>();
    Map<Integer, String> mapItems  = new LinkedHashMap<>();

    /**
     * Creates new form GuiCollectionFull
     */
    public GuiCollectionFull() {
        initComponents();
        dlm = new DefaultListModel<>();
        jListItem.setModel(dlm);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jScrollPane1          = new javax.swing.JScrollPane();
        jListItem             = new javax.swing.JList<>();
        jButtonSaveToList     = new javax.swing.JButton();
        jLabelListCount       = new javax.swing.JLabel();
        jButtonInsertFromList = new javax.swing.JButton();
        jButtonSaveToSet      = new javax.swing.JButton();
        jLabelSetCount        = new javax.swing.JLabel();
        jButtonInsertFromSet  = new javax.swing.JButton();
        jButtonSaveToMap      = new javax.swing.JButton();
        jLabelMapCount        = new javax.swing.JLabel();
        jButtonInsertFromMap  = new javax.swing.JButton();
        jLabelItem            = new javax.swing.JLabel();
        jTextFieldItem        = new javax.swing.JTextField();
        jButtonClearAll       = new javax.swing.JButton();
        jButtonAdd            = new javax.swing.JButton();
        jButtonUpdate         = new javax.swing.JButton();
        jButtonDelete         = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Proyek 4 – List, Set, dan Map");

        jListItem.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                jListItemValueChanged(evt);
            }
        });
        jScrollPane1.setViewportView(jListItem);

        jButtonSaveToList.setText("save to List ->");
        jButtonSaveToList.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSaveToListActionPerformed(evt);
            }
        });

        jLabelListCount.setText("Data tersimpan = 0");

        jButtonInsertFromList.setText("<- insert data List");
        jButtonInsertFromList.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonInsertFromListActionPerformed(evt);
            }
        });

        jButtonSaveToSet.setText("save to Set ->");
        jButtonSaveToSet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSaveToSetActionPerformed(evt);
            }
        });

        jLabelSetCount.setText("Data tersimpan = 0");

        jButtonInsertFromSet.setText("<- insert data Set");
        jButtonInsertFromSet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonInsertFromSetActionPerformed(evt);
            }
        });

        jButtonSaveToMap.setText("save to Map ->");
        jButtonSaveToMap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSaveToMapActionPerformed(evt);
            }
        });

        jLabelMapCount.setText("Data tersimpan = 0");

        jButtonInsertFromMap.setText("<- insert data Map");
        jButtonInsertFromMap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonInsertFromMapActionPerformed(evt);
            }
        });

        jLabelItem.setText("Item name:");

        jButtonClearAll.setText("clear all");
        jButtonClearAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonClearAllActionPerformed(evt);
            }
        });

        jButtonAdd.setText("add");
        jButtonAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAddActionPerformed(evt);
            }
        });

        jButtonUpdate.setText("update");
        jButtonUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonUpdateActionPerformed(evt);
            }
        });

        jButtonDelete.setText("delete");
        jButtonDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonDeleteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 160,
                        javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    // LIST row
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButtonSaveToList)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelListCount))
                    .addComponent(jButtonInsertFromList)
                    // SET row
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButtonSaveToSet)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelSetCount))
                    .addComponent(jButtonInsertFromSet)
                    // MAP row
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButtonSaveToMap)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelMapCount))
                    .addComponent(jButtonInsertFromMap)
                    // Item name
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelItem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextFieldItem, javax.swing.GroupLayout.PREFERRED_SIZE, 130,
                                javax.swing.GroupLayout.PREFERRED_SIZE))
                    // CRUD row
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButtonClearAll)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonAdd)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonUpdate)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonDelete)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 320,
                            javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        // List
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButtonSaveToList)
                            .addComponent(jLabelListCount))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonInsertFromList)
                        .addGap(8, 8, 8)
                        // Set
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButtonSaveToSet)
                            .addComponent(jLabelSetCount))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonInsertFromSet)
                        .addGap(8, 8, 8)
                        // Map
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButtonSaveToMap)
                            .addComponent(jLabelMapCount))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonInsertFromMap)
                        .addGap(12, 12, 12)
                        // Item name
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelItem)
                            .addComponent(jTextFieldItem, javax.swing.GroupLayout.PREFERRED_SIZE,
                                    javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        // CRUD
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButtonClearAll)
                            .addComponent(jButtonAdd)
                            .addComponent(jButtonUpdate)
                            .addComponent(jButtonDelete))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>

    // ── Event handlers ────────────────────────────────────────────────

    private void jListItemValueChanged(javax.swing.event.ListSelectionEvent evt) {
        if (!evt.getValueIsAdjusting()) {
            String val = jListItem.getSelectedValue();
            if (val != null) jTextFieldItem.setText(val);
        }
    }

    // CRUD
    private void jButtonAddActionPerformed(java.awt.event.ActionEvent evt) {
        String item = jTextFieldItem.getText().trim();
        if (!item.isEmpty()) {
            dlm.addElement(item);
            jTextFieldItem.setText("");
            jTextFieldItem.requestFocus();
        }
    }

    private void jButtonUpdateActionPerformed(java.awt.event.ActionEvent evt) {
        int idx = jListItem.getSelectedIndex();
        String item = jTextFieldItem.getText().trim();
        if (idx >= 0 && !item.isEmpty()) {
            dlm.setElementAt(item, idx);
            jTextFieldItem.setText("");
        } else {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Pilih item dari list dan isi nama baru!", "Perhatian",
                javax.swing.JOptionPane.WARNING_MESSAGE);
        }
    }

    private void jButtonDeleteActionPerformed(java.awt.event.ActionEvent evt) {
        int idx = jListItem.getSelectedIndex();
        if (idx >= 0) {
            dlm.removeElementAt(idx);
            jTextFieldItem.setText("");
        } else {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Pilih item yang akan dihapus!", "Perhatian",
                javax.swing.JOptionPane.WARNING_MESSAGE);
        }
    }

    private void jButtonClearAllActionPerformed(java.awt.event.ActionEvent evt) {
        dlm.clear();
        jTextFieldItem.setText("");
    }

    // LIST
    private void jButtonSaveToListActionPerformed(java.awt.event.ActionEvent evt) {
        listItems.clear();
        for (int i = 0; i < dlm.getSize(); i++) {
            listItems.add(dlm.getElementAt(i));
        }
        jLabelListCount.setText("Data tersimpan = " + listItems.size());
    }

    private void jButtonInsertFromListActionPerformed(java.awt.event.ActionEvent evt) {
        if (listItems.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "List kosong! Klik 'save to List' dulu.");
            return;
        }
        for (String item : listItems) {
            dlm.addElement(item);
        }
    }

    // SET
    private void jButtonSaveToSetActionPerformed(java.awt.event.ActionEvent evt) {
        setItems.clear();
        for (int i = 0; i < dlm.getSize(); i++) {
            setItems.add(dlm.getElementAt(i));
        }
        jLabelSetCount.setText("Data tersimpan = " + setItems.size());
    }

    private void jButtonInsertFromSetActionPerformed(java.awt.event.ActionEvent evt) {
        if (setItems.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Set kosong! Klik 'save to Set' dulu.");
            return;
        }
        for (String item : setItems) {
            dlm.addElement(item);
        }
    }

    // MAP
    private void jButtonSaveToMapActionPerformed(java.awt.event.ActionEvent evt) {
        mapItems.clear();
        for (int i = 0; i < dlm.getSize(); i++) {
            mapItems.put(i, dlm.getElementAt(i));
        }
        jLabelMapCount.setText("Data tersimpan = " + mapItems.size());
    }

    private void jButtonInsertFromMapActionPerformed(java.awt.event.ActionEvent evt) {
        if (mapItems.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Map kosong! Klik 'save to Map' dulu.");
            return;
        }
        for (Map.Entry<Integer, String> entry : mapItems.entrySet()) {
            dlm.addElement(entry.getValue());
        }
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException |
                 IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GuiCollectionFull.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new GuiCollectionFull().setVisible(true));
    }

    // Variables declaration - do not modify
    private javax.swing.JButton jButtonAdd;
    private javax.swing.JButton jButtonClearAll;
    private javax.swing.JButton jButtonDelete;
    private javax.swing.JButton jButtonInsertFromList;
    private javax.swing.JButton jButtonInsertFromMap;
    private javax.swing.JButton jButtonInsertFromSet;
    private javax.swing.JButton jButtonSaveToList;
    private javax.swing.JButton jButtonSaveToMap;
    private javax.swing.JButton jButtonSaveToSet;
    private javax.swing.JButton jButtonUpdate;
    private javax.swing.JLabel jLabelItem;
    private javax.swing.JLabel jLabelListCount;
    private javax.swing.JLabel jLabelMapCount;
    private javax.swing.JLabel jLabelSetCount;
    private javax.swing.JList<String> jListItem;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextFieldItem;
    // End of variables declaration
}
