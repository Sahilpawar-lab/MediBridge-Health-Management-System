/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package medibridge_clg_project69;

import java.awt.Component;
import javax.swing.DefaultCellEditor;
import javax.swing.JCheckBox;
import javax.swing.JTable;

/**
 *
 * @author SAHIL PAWAR
 */
public class Patient_TableActionCellEditor extends DefaultCellEditor{

    private Patient_TableActionEvent event;
    public Patient_TableActionCellEditor(Patient_TableActionEvent event) {
        super(new JCheckBox());
        this.event=event;   
    }

    
    
    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        Patient_PanelAction action=new Patient_PanelAction();
        action.initEvent(event, row);
        return action;
    }
    
    
    
}
