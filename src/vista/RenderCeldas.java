package vista;

import java.awt.Color;
import java.awt.Component;

import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class RenderCeldas extends DefaultTableCellRenderer{
	 public Component getTableCellRendererComponent(JTable table,
		      Object value,
		      boolean isSelected,
		      boolean hasFocus,
		      int row,
		      int column)
		   {
		      super.getTableCellRendererComponent (table, value, isSelected, hasFocus, row, column);
		      if ( row % 2 == 0)
		      {
		    	 if (row == 0) {
		    		 this.setOpaque(true);
		    		 this.setBackground(Color.RED);
		    		 this.setForeground(Color.YELLOW);
		    		 this.setRequestFocusEnabled(true);
		    	 } else
		    	 {
		    		 this.setForeground(Color.WHITE);
		    		 this.setBackground(Color.GRAY);
			    	 //this.setForeground(Color.WHITE);
			    	 //this.setBackground(Color.BLUE);
		    	 }
		    	  /*
		         this.setOpaque(true);
		         this.setBackground(Color.RED);
		         this.setForeground(Color.YELLOW);
		         */
		      } else {
		    	  this.setOpaque(true);
		    	  this.setBackground(Color.WHITE);
		    	  //this.setBackground(Color.GRAY);
		    	  this.setForeground(Color.BLACK);
		         //this.setOpaque(true);
		         //this.setBackground(Color.CYAN);
		         //this.setForeground(Color.BLACK);
		      }

		      return this;
		   }
}



