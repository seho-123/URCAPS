package com.wsi.NG4Cobot.program;


import javax.swing.JTextField;

public class NG4data {
	private JTextField actCurrent = new JTextField();
	private JTextField AHC_Current = new JTextField();
	private JTextField OSC_Excur = new JTextField();
	private JTextField OSC_Amplit = new JTextField();
	private JTextField IND_Dist = new JTextField();
	private JTextField TVL_Speed = new JTextField();	
	private String st;
	private int kk ;

	public  NG4data(){	
		

		ScriptSender sender = new ScriptSender();
		ScriptCommand senderCommand = new ScriptCommand("sendercommand");
		
		ScriptExporter export = new ScriptExporter();
		ScriptCommand commandString = new ScriptCommand("commandString");
		
	
		new Thread (new Runnable() {
			@Override
			public void run() {
				while(true) {
					//senderCommand.appendLine("set_digital_out(1,False)");
					senderCommand.appendLine("write_output_float_register(24,1.999)");
					senderCommand.appendLine("ActCurrent = read_output_float_register(24)");
					//senderCommand.appendLine("AHC_Current = read_output_float_register(25)");
					//senderCommand.appendLine("OSC_Excur = read_output_float_register(26)");
					//senderCommand.appendLine("OSC_Amplit = read_output_float_register(27)");
					//senderCommand.appendLine("IND_Dist = read_output_float_register(28)");
					//senderCommand.appendLine("TVL_Speed = read_output_float_register29)");
					senderCommand.setAsSecondaryProgram();
					sender.sendScriptCommand(senderCommand);
							
					//actCurrent.setText( export.exportStringFromURScript(commandString,"ActCurrent"));
					 kk = export.exportIntegerFromURScript(commandString,"ActCurrent");
					//AHC_Current.setText( export.exportStringFromURScript(commandString,"AHC_Current"));
					//OSC_Excur.setText(export.exportStringFromURScript(commandString,"OSC_Excur"));
					//OSC_Amplit.setText(export.exportStringFromURScript(commandString,"OSC_Amplit"));
					//IND_Dist.setText( export.exportStringFromURScript(commandString,"IND_Dist"));
					//TVL_Speed.setText( export.exportStringFromURScript(commandString,"TVL_Speed"));
					System.out.println("ActCurrent ="+ kk);
					System.out.println("Hello");
				}
				
			}}).start();
		
	}
	
	
	public String getActcurrent() {
		
		return Integer.toString(kk);//actCurrent.getText();
		
	}

}
