package com.wsi.seventhaxis.installation;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.DecimalFormat;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import com.ur.urcap.api.contribution.InstallationNodeContribution;
import com.ur.urcap.api.contribution.installation.swing.SwingInstallationNodeView;
import com.ur.urcap.api.domain.userinteraction.keyboard.KeyboardNumberInput;
import com.ur.urcap.api.domain.userinteraction.keyboard.KeyboardTextInput;
import com.wsi.seventhaxis.installation.*;

public class SeventhaxisInstallationNodeView implements SwingInstallationNodeView<SeventhaxisInstallationNodeContribution>{

	private static final int MAXIMUM_FRACTION_DIGITS = 8;
	

	private final Style style;
	private JTextField positiveDouble = new JTextField();
	private JTextField speedDouble = new JTextField();
	private JTextField posDouble = new JTextField();
//	private JTextField text = new JTextField();
	private JTextField startpoint = new JTextField();
	private JTextField endpoint = new JTextField();
	//private JLabel unit; 
	private JTextArea logTextArea = new JTextArea(); 
	//private JTextField SPD;
	//private JTextField updateposition = new JTextField();
	//private JTextField receivedData = new JTextField();
	//private JTextField pos = new JTextField();
	public SeventhaxisInstallationNodeView(Style style  ) {
		this.style = style;
		
	}
	
	public void setPositiveDouble(Double value) {
		DecimalFormat df = new DecimalFormat("#");
		df.setMaximumFractionDigits(MAXIMUM_FRACTION_DIGITS);
		String stringValue = df.format((double) value);
		positiveDouble.setText(stringValue);

	}
	
	public void setSpeedDouble(Double value) {
		DecimalFormat df = new DecimalFormat("#");
		df.setMaximumFractionDigits(MAXIMUM_FRACTION_DIGITS);
		String spdstringValue = df.format((double) value);
		speedDouble.setText(spdstringValue);
	}
	
	public void setposDouble(Double value) {
		DecimalFormat df = new DecimalFormat("#");
		df.setMaximumFractionDigits(MAXIMUM_FRACTION_DIGITS);
		String posstringValue = df.format((double) value);
		posDouble.setText(posstringValue);
	}
	
	//public void setText(String value) {
	//text.setText(value);
	//}

	@Override
	public void buildUI(JPanel panel, SeventhaxisInstallationNodeContribution contribution) {
		
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		
		positiveDouble.setHorizontalAlignment(JTextField.RIGHT);
		speedDouble.setHorizontalAlignment(JTextField.RIGHT);
		posDouble.setHorizontalAlignment(JTextField.RIGHT);
		//pos.setHorizontalAlignment(JTextField.LEFT);
		//contribution.updateposition();
		//contribution.updatespeed();
		
		panel.add(createVerticalSpacing());
		Box posspeedBox = posspeedBox(contribution);
		panel.add(posspeedBox);
		
		panel.add(createVerticalSpacing());
		Box connections = connections(contribution);
		panel.add(connections);
		
		//panel.add(createLabelInputField("Move to Position(in): ", positiveDouble, new MouseAdapter() {
			
		//	@Override
		//	public void mousePressed(MouseEvent e) {
		//		KeyboardNumberInput<Double> keyboardInput = contribution.getKeyboardForPositiveNumber();
	//			keyboardInput.show(positiveDouble, contribution.getCallbackForPositiveNumber());
		//	}
	//	}));
		
		panel.add(createVerticalSpacing());
		Box mvBox = positionmv(contribution);
		panel.add(mvBox);
		
		panel.add(createVerticalSpacing());
		Box spdBox = spdBox(contribution);
		panel.add(spdBox);
		
		panel.add(createVerticalSpacing());
		Box setBox = setBox(contribution);
		panel.add(setBox);
		
		//panel.add(createVerticalSpacing());
		//Box stBox = startpointBox(contribution);
		//panel.add(stBox);
		
		//panel.add(createVerticalSpacing());
		//Box edBox = endpointBox(contribution);
		//panel.add(edBox);
		
		
		panel.add(createVerticalSpacing());
		Box fwrwBox = fwrwBox(contribution);
		panel.add(fwrwBox);

		
		//panel.add(createLabelInputField("Current Speed(in/s): ", speedDouble, new MouseAdapter() {
			//@Override
			//public void mousePressed(MouseEvent e) {
				//KeyboardNumberInput<Double> keyboardInput = contribution.getKeyboardForPositiveNumber();
				//keyboardInput.show(speedDouble, contribution.currentspd());
			//}
		//}));
		
		//panel.add(createVerticalSpacing());
		//Box receivedBox = receivedBox(contribution);
		//panel.add(receivedBox);		
		
		panel.add(createVerticalSpacing());
		//JTextArea logTextArea = new JTextArea();
	    JScrollPane logScrollPane = new JScrollPane(logTextArea);
	    logScrollPane.setSize(500, 30);
	    panel.add(logScrollPane,BorderLayout.EAST);
	    
	    
		panel.add(createVerticalSpacing());
		JRadioButton optionA = new JRadioButton("Enable");
        JRadioButton optionB = new JRadioButton("Disable");
        
   
        // Group the radio buttons
        ButtonGroup group = new ButtonGroup();
        group.add(optionA);
        group.add(optionB);
        
        panel.add(optionA);
        panel.add(optionB);
        
        if(optionA.isSelected()) {
        	//provider.get().enable();
        	
        }
        else if(optionB.isSelected()) {
        	//provider.get().disable();
        	
        }

	}
	
	
	private Box createLabelInputField(String label, final JTextField inputField, MouseAdapter mouseAdapter) {
		Box horizontalBox = Box.createHorizontalBox();
		horizontalBox.setAlignmentX(Component.LEFT_ALIGNMENT);

		JLabel jLabel = new JLabel(label);
		if(inputField != null) {
			inputField.setFocusable(false);
			inputField.setPreferredSize(style.getInputfieldDimension());
			inputField.setMaximumSize(inputField.getPreferredSize());
			inputField.addMouseListener(mouseAdapter);
	
			horizontalBox.add(jLabel);
			horizontalBox.add(inputField);}
		else {
			horizontalBox.add(jLabel);
		}
		
	
		
		return horizontalBox;
	}
	

	
	/*private Box positionmv(final SeventhaxisInstallationNodeContribution installationNode) {
		
		Box positionBox = createLabelInputField("Move Point: ", null, new MouseAdapter() {
		});
		
		JButton positionButton = new JButton("GO");
		positionButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.sMove();
			}
		});
		
		positionBox.add(createHorizontalSpacing());
		positionBox.add(positionButton);
		positionBox.add(createHorizontalSpacing());
		
		return positionBox;
		
	}*/
	
/*
	private Box startpointBox(final SeventhaxisInstallationNodeContribution installationNode) {
		
		Box startsetBox = createLabelInputField("Start Point: ", null, new MouseAdapter() {
		});

		JButton setstartpointButton = new JButton("Set");
		setstartpointButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.fwON();;
			}
		});

		startsetBox.add(createHorizontalSpacing());
		startsetBox.add(setstartpointButton);
		startsetBox.add(createHorizontalSpacing());

		return startsetBox;
	}
	
	private Box endpointBox(final SeventhaxisInstallationNodeContribution installationNode) {
		
		Box endsetBox = createLabelInputField("End Point: ", null, new MouseAdapter() {
		});

		JButton setendpointButton = new JButton("Set");
		setendpointButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.fwON();;
			}

		});

		endsetBox.add(createHorizontalSpacing());
		endsetBox.add(setendpointButton);
		endsetBox.add(createHorizontalSpacing());

		return endsetBox;
	}
	
	private Box receivedBox(final SeventhaxisInstallationNodeContribution installationNode) {
		
		Box recvBox = Box.createHorizontalBox();
		recvBox.add(createVerticalSpacing());
		recvBox.add(new JLabel("Received"));
		JTextField txtbx = installationNode.
		txtbx.setEditable(false);
		txtbx.setText(installationNode.receivedData().toString());
		
		recvBox.add(createVerticalSpacing());
		recvBox.add(txtbx);
		
		
		return recvBox;
	}
	*/
	

	private Box posspeedBox(final SeventhaxisInstallationNodeContribution installationNode) {
	
		Box positionBox = Box.createHorizontalBox();
		positionBox.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		Dimension a = new Dimension(1000,30);
		positionBox.setMaximumSize(a);
		positionBox.setPreferredSize(a);
		positionBox.add(new JLabel("Current Position: "));
		
		JTextField pos = installationNode.getcurretposition();
		//pos.setText(installationNode.getcurretposition().getText());
		pos.setEditable(false);
		//pos.setHorizontalAlignment(JTextField.LEFT);
		
		positionBox.add(pos);
	
		positionBox.add(createHorizontalSpacing());
		positionBox.add(new JLabel("Current Speed: "));
		
		JTextField spd = installationNode.getcurretspeed();
		spd.setEditable(false);
		spd.setHorizontalAlignment(JTextField.LEFT);
		
		positionBox.add(spd);
	
		return positionBox;
}
	
	private Box connections(final SeventhaxisInstallationNodeContribution installationNode) {
		
		Box connBox = Box.createHorizontalBox();
		connBox.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		JButton jconnect = new JButton("Connect");
		jconnect.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.startudp();

			}
			
		});
		
		JButton jdisconnect = new JButton("Disconnect");
		jdisconnect.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.endudp();
			}
		});
		
		
		JButton jreset = new JButton("Reset");
		jreset.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.reset();
			}
		});
		
		//connBox.add(createHorizontalSpacing());
		connBox.add(jconnect);
		connBox.add(createHorizontalSpacing());
		connBox.add(jdisconnect);
		connBox.add(createHorizontalSpacing());
		connBox.add(jreset);
		
		
		return connBox;

		
	}
	
	private Box positionmv(final SeventhaxisInstallationNodeContribution installationNode) {
		
		Box mvBox = createLabelInputField("Move to Position(in): ", posDouble, new MouseAdapter() {
			
			@Override
			public void mousePressed(MouseEvent e) {
				KeyboardNumberInput<Double> keyboardInput = installationNode.getKeyboardForPosition();
				keyboardInput.show(posDouble, installationNode.despos());
			}
		});
		
		JButton positionButton = new JButton("GO");
		positionButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.sMove();
			}
		});
		
		
		mvBox.add(createHorizontalSpacing());
		mvBox.add(positionButton);
		mvBox.add(createHorizontalSpacing());
		
		return mvBox;
		
	}
	
	private Box spdBox(final SeventhaxisInstallationNodeContribution installationNode) {
		
		Box spBox = createLabelInputField("Desire Speed(in/s): ", speedDouble, new MouseAdapter() {
			
			@Override
			public void mousePressed(MouseEvent e) {
				KeyboardNumberInput<Double> keyboardInput = installationNode.getKeyboardForPositiveNumber();
				keyboardInput.show(speedDouble, installationNode.currentspd());
			}
		});
		
		return spBox;
	}
	
	private Box setBox(final SeventhaxisInstallationNodeContribution installationNode) {
		
		Box startsetBox = Box.createHorizontalBox();
		startsetBox.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		startsetBox.add(new JLabel("Start Position: "));
		
		JButton setstartpointButton = new JButton("Set");
		setstartpointButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.startp();;
			}
		});
		
		startsetBox.add(createHorizontalSpacing());
		startsetBox.add(setstartpointButton);
		startsetBox.add(createHorizontalSpacing());
		
		startsetBox.add(new JLabel("End Position: "));
		
		JButton setendpointButton = new JButton("Set");
		setendpointButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.endp();;
			}
		});
		
		startsetBox.add(createHorizontalSpacing());
		startsetBox.add(setendpointButton);
		startsetBox.add(createHorizontalSpacing());
			
		
		JButton actionButton = new JButton("GO");
		actionButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.actionMove();
			}
		});
		
		startsetBox.add(actionButton);
		startsetBox.add(createHorizontalSpacing());
		
		JButton stopButton = new JButton("Stop");
		stopButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.sstop();
			}
		});

		startsetBox.add(createHorizontalSpacing());
		startsetBox.add(stopButton);


		return startsetBox;
		
		
	}
	
	
	private Box fwrwBox(final SeventhaxisInstallationNodeContribution installationNode) {
		
		Box mvBox = createLabelInputField("Jog: ", null, new MouseAdapter() {
		});
		
		
		

		JButton fwButton = new JButton("FW");
		
		fwButton.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.fwON();
		
			}
			@Override
			public void mouseReleased(MouseEvent e) {
				installationNode.sOFF();
				
			}
		});
		
		//fwButton.addActionListener(l){
		//	installationNode.generateScript(writer);
		//};
		
		JButton rwButton = new JButton("RW");
		
		rwButton.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.rwON();
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				installationNode.sOFF();
				
			}
		});
		


		mvBox.add(createHorizontalSpacing());
		mvBox.add(fwButton);
		mvBox.add(createHorizontalSpacing());
		mvBox.add(rwButton);

		//UdpCom sendreceive = new UdpCom();

		//mvBox.add(sendreceive);

		
		return mvBox;
	}
	
	
	
	
	
	private Component createHorizontalSpacing() {
		return Box.createRigidArea(new Dimension(style.getHorizontalSpacing(), 0));
	}
	
	private Component createVerticalSpacing() {
		return Box.createRigidArea(new Dimension(0, style.getVerticalSpacing()));
	}
	
	public void log(String message) {
	    	logTextArea.append(message + "\n");

	        logTextArea.setCaretPosition(logTextArea.getDocument().getLength());
	    }
	


}
