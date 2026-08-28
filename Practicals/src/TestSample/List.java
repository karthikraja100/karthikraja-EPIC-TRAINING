package TestSample;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class List {
public static void main(String[]a) {
	JFrame f = new JFrame("SSS");
	f.setDefaultCloseOperation(f.EXIT_ON_CLOSE);
	f.setSize(400,300);
	
	JLabel label = new JLabel("SSS");
	
	String[]languages= {"C++","Java","Py"};
	JList list = new JList(languages);
	list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
	
	JScrollPane sp=new JScrollPane(list);
	JButton btn = new JButton("MyDetails");
	JTextArea textarea = new JTextArea();
	
	btn.addActionListener(new ActionListener(){

		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			java.util.List selected = list.getSelectedValuesList();
			if(selected.isEmpty()) {
				textarea.setText("No Items");
			}else {
				textarea.setText("Selected List\n"+String.join("\n", selected));
			}
			
		}
						
	});
	
	f.add(label,BorderLayout.NORTH);
	f.add(sp,BorderLayout.CENTER);
	f.add(btn,BorderLayout.SOUTH);
	f.add(textarea,BorderLayout.EAST);
	f.setVisible(true);
	
}
}