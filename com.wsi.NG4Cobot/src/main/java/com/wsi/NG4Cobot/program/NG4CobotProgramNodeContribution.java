package com.wsi.NG4Cobot.program;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.math.BigInteger;
import java.net.Socket;
import java.net.UnknownHostException;
import java.security.MessageDigest;
import java.util.Scanner;

import javax.swing.JTextField;

import org.omg.CORBA.portable.InputStream;

import com.ur.urcap.api.contribution.ProgramNodeContribution;
import com.ur.urcap.api.contribution.program.ProgramAPIProvider;
import com.ur.urcap.api.domain.data.DataModel;
import com.ur.urcap.api.domain.script.ScriptWriter;
import com.ur.urcap.api.domain.undoredo.UndoRedoManager;
import com.ur.urcap.api.domain.userinteraction.inputvalidation.InputValidationFactory;
import com.ur.urcap.api.domain.userinteraction.keyboard.KeyboardInputCallback;
import com.ur.urcap.api.domain.userinteraction.keyboard.KeyboardInputFactory;
import com.ur.urcap.api.domain.userinteraction.keyboard.KeyboardNumberInput;
import com.wsi.NG4Cobot.program.NG4CobotProgramNodeContribution;


public class NG4CobotProgramNodeContribution implements ProgramNodeContribution {
	
	private final ProgramAPIProvider apiProvider;
	private final NG4CobotProgramNodeView view;
	private final DataModel model;
	private final UndoRedoManager undoRedoManager;
	//private boolean enable;
	//private final InstallationAPIProvider instapiProvider;
	
	private static final String POSITIVE_DOUBLE = "PositiveDouble";
	private static final String POSITION_DOUBLE = "PositionDouble";
	private static final String INDEX_DOUBLE = "IndexDouble";
	
	///// CMD for id #1 ///////
	private static final String EREFS1 = "08001024A8";
	private static final String EREFP1 = "08001024A8";
	private static final String MODE_PE1 = "0800105909BFC0870080";
	private static final String MODE_SE1 = "0800105909B3C0830070";
	private static final String CSPD1 = "08001024A0";
	private static final String UPD1 = "04001001081D"; 
	private static final String APOS_REQ1 = "080010B00500A1022898"; 
	private static final String ASPD_REQ1 = "080010B00500A1022C9C"; 
	private static final String SRL_REQ1 = "080010B00400A1090E84"; 
	private static final String RESET1 = "04001004021A"; 
	private static final String STOP1 = "04001001C4D9";
	
	private static final String EREFS25 = "08019024A8";
	private static final String EREFP25 = "08019024A8"; 
	private static final String MODE_PE25 = "0801905909BFC0870001";
	private static final String MODE_SE25 = "0801905909B3C08300F1";
	private static final String CSPD25 = "08019024A0";
	private static final String UPD25 = "04019001089E"; 
	private static final String APOS_REQ25 = "080190B00500A1022819";
	private static final String ASPD_REQ25 = "080190B00500A1022C1D"; 
	private static final String SRL_REQ25 = "080190B00400A1090E05";
	private static final String RESET25 = "04019004029B"; 
	private static final String STOP25 = "04019001C45A";
	
	//private final SeventhaxisInstallationNodeView view;
	//private final DataModel model;
	private final InputValidationFactory validatorFactory;
	private final KeyboardInputFactory keyboardInputFactory;
	private MessageDigest messageDigest;
	private final IOHelper iohelper;  
	private UdpCom sevenudp ;//= new UdpCom();
	private double speed = 0;
	private long dest = 0;
	private float indexp = 0;
	private double gaspd = 0;
	private JTextField  sendDataField;
	private JTextField receivedDataField;
	public JTextField pos = new JTextField();
	private boolean connection = false;
	private JTextField currentposition = new JTextField();
	private JTextField currentspeed = new JTextField();
	private JTextField respData = new JTextField();
	
	private long lapos = 0;
	private long startpoint = 0;
	private long endpoint = 0;

	private boolean itrpt = true;
	
	private boolean enNG4control = true;
	private boolean enCobot = false;
	//private static final String HOST = "192,168,170,11";
	//private static final int PORT = 30548;
	public boolean direction = true;
	private boolean dir = true;
	private int motioncompleted = 1;
	private long go = 0;
	//private int indexWorking;
	private int tvlWorking;
	private int tvlDone;
	//private boolean motionstop = false;
	//private static final boolean debug = false;
	private boolean single = true;
	private boolean continues = false;
	

	
	public NG4CobotProgramNodeContribution(ProgramAPIProvider apiProvider, NG4CobotProgramNodeView view,
			DataModel model) {
		
		//apiProvider = (ProgramAPIProvider) apiProvider.getProgramAPI();
		this.apiProvider = apiProvider;
		this.view = view;
		this.model = model;
		this.undoRedoManager = this.apiProvider.getProgramAPI().getUndoRedoManager();
	
		
		//this.view = view;
		//this.model = model;
		this.keyboardInputFactory = apiProvider.getUserInterfaceAPI().getUserInteraction().getKeyboardInputFactory();
		this.validatorFactory = apiProvider.getUserInterfaceAPI().getUserInteraction().getInputValidationFactory();
		//this.iohelper = new IOHelper(context.getAPIProvider().getApplicationAPI().getIOModel());
		this.iohelper = new IOHelper(apiProvider.getProgramAPI().getIOModel());
		//this.ioHelper = new IOHelper(context.getAPIProvider().getApplicationAPI().getIOModel()); //initialization
		
		this.sendDataField = new JTextField();
		this.receivedDataField = new JTextField(30);
		 

	}

	@Override
	public void openView() {
		view.log( "openView - STARTED");
		view.setPositiveDouble(getPositiveDouble());
		view.setSpeedDouble(getPositiveDouble());
		view.setposDouble(getPositionDouble());
		//view.setindexDouble(getIndexDouble());
		
		//goLeft();
		//startLeft();
		//sstop();
		//singlePath() ;
		
		//enNG4control();
		//startudp();
		
	}

	@Override
	public void closeView() {
		// TODO Auto-generated method stub
		view.log( "closedView - STOPPED");
		//endudp();
		
	}

	@Override
	public String getTitle() {
		// TODO Auto-generated method stub
		return "Seventh Axis";
	}

	@Override
	public boolean isDefined() {
		//view.log( "isDefined - isDefined");
		return true;
	}

	
	
	@Override
	public void generateScript(ScriptWriter writer) {
		// TODO Auto-generated method stub
		//programenable = true;
	/*	
		writer.appendLine("def calculate_point_to_move_towards(feature, direction, position_distance):\n" + 
				"    local posDir=[direction[0], direction[1], direction[2]]\n" + 
				"    if (norm(posDir) < 1e-6):\n" + 
				"      return get_target_waypoint()\n" + 
				"    end\n" + 
				"    local direction_vector_normalized=normalize(posDir)\n" + 
				"    local displacement_pose=p[direction_vector_normalized[0] * position_distance,direction_vector_normalized[1] * position_distance,direction_vector_normalized[2] * position_distance,0,0,0]\n" + 
				"    local wanted_displacement_in_base_frame=pose_sub(pose_trans(feature, displacement_pose), feature)\n" + 
				"    return pose_add(get_target_waypoint(), wanted_displacement_in_base_frame)\n" +
				"  end\n" 
				);
	*/			
		try {
				//startudp();
				//tvlDone = 0;
				tvlWorking = 0; 
				itrpt = false;			
				Thread.sleep(500);		
				itrpt = true; 
				
				stopthread();
				ckmotor();

				execution1();	
				
			}catch (Exception e) {
				e.printStackTrace();
				
		}		
		
	}
	
	
	public void stopthread() {
		
		new Thread (new Runnable() {
			@Override
			public void run() {

				try {
										
			    	RobotTester robot = new RobotTester("127.0.0.1", 29999);
			    	view.log( "Connected to robot.");
			        robot.nextInput();               //Read and print robot's welcome message
			        
			        while(itrpt) {
			        
			        if(sendToDashboard(robot, "programState", "STOPPED") == 1) {
			        	
						itrpt = false;
	            		sstop();
	
	            		view.log( "motion STOPPED");           		
	            		
	            		robot.close();
			        }
			        
			        }
			        
			        
				}catch (Exception e) {
					e.printStackTrace();
				
					
				}
			}}).start();
			
		
	}
	
	public void ckmotor() {
		
		new Thread (new Runnable() {
			@Override
			public void run() {

				try {
					ScriptSender sender = new ScriptSender();
					ScriptCommand senderCommand = new ScriptCommand("sendercommand");
					
					 while (itrpt) {
						 Thread.sleep(500);
						 view.log("comp tvlw spd :"+ motioncompleted+" "+ tvlWorking+" "+gaspd);
						 if (motioncompleted == 0 &&  tvlWorking == 1) {
							 
							Thread.sleep(1000);
						 
							 if((int)(gaspd*100) == 0 ) {
								// view.log("SPEED "+gaspd);
								 tvlWorking = 0;
	
								senderCommand.appendLine("set_digital_out(2,True)");
								senderCommand.setAsSecondaryProgram();
								sender.sendScriptCommand(senderCommand);
								
								view.log("TVL DONE");
						 		sstop(); // force motioncompleted = 1 
						 		Thread.sleep(1000);
						 		
							 }
						}	
					}
						
				
				}catch (Exception e) {
					e.printStackTrace();
				
					
				}
			}}).start();
			
			
		
	}
	
	public void execution1() {
		new Thread (new Runnable() {
			@Override
			public void run() {
				int state = 10;
				try {
					

			        while (itrpt)	{
			        	
			        	switch (state) {
			        	
			        	case 10:
			        		
							ScriptExporter export = new ScriptExporter();
							ScriptCommand commandString = new ScriptCommand("commandString"); 
							commandString.setAsSecondaryProgram();
							
							commandString.appendLine("ActCurrent = 	read_output_float_register(0)");
							int st = export.exportIntegerFromURScript(commandString,"ActCurrent");
							
							if (motioncompleted == 1 && tvlWorking == 0 && st > 0)  state = 20;
							else state = 10;
						
							break;
							
						
			        	case 20:
		
							sMove(dir); 
	
							dir = !dir ;

							state = 10;
							
							break;
						}

					}
				
				}catch (Exception e) {
					e.printStackTrace();
				
					
				}
			}}).start();
			
	}
/*
	public void execution() {
		new Thread (new Runnable() {
			@Override
			public void run() {
				int state = 10;
				try {
					ScriptSender sender = new ScriptSender();
					ScriptCommand senderCommand = new ScriptCommand("sendercommand");
										
			    	RobotTester robot = new RobotTester("127.0.0.1", 29999);
			    	view.log( "Connected to robot.");
			        robot.nextInput();               //Read and print robot's welcome message
			        
			        while (itrpt)	{
			        	
						switch (state) {
						
						
							case 10:
								
								if (motioncompleted == 1 && tvlWorking == 0 ) state = 20;
								else if (motioncompleted == 0 && gaspd == 0 && tvlWorking == 1) state = 30;
								else if(sendToDashboard(robot, "programState", "STOPPED") == 1) state = 40;
								else state = 10;
								
								break;
								
							case 20:
								
								Thread.sleep(2000); //for NG4 delay
								sMove(dir); 
								Thread.sleep(2000); // for internal delay variable update gaspd and motioncompleted
			
								dir = !dir ;	
								
								state = 10;
									
								break;
								
							case 30:				
								
								senderCommand.appendLine("set_digital_out(1,False)");
								senderCommand.setAsSecondaryProgram();
								sender.sendScriptCommand(senderCommand);

								view.log("TVL DONE");
								sstop(); // force motioncompleted = 1 
								tvlWorking = 0;
								Thread.sleep(2000);
								
								state = 10;
								break;
					
								
							case 40:
								
								itrpt = false;
			            		sstop();
			
			            		view.log( "motion STOPPED");
			            		
			            		state = 10;
			            		
			            		robot.close();
			            		
			            		break;
			
							}
					}
				
				}catch (Exception e) {
					e.printStackTrace();
				
					
				}
			}}).start();
			
	}
	
	public void NG4proc() {
		new Thread (new Runnable() {
			@Override
			public void run() {
				int state = 10;
				try {
					//ScriptSender sender = new ScriptSender();
					//ScriptCommand senderCommand = new ScriptCommand("sendercommand");
										
			    	//RobotTester robot = new RobotTester("127.0.0.1", 29999);
			    //	view.log( "Connected to robot.");
			      //  robot.nextInput();               //Read and print robot's welcome message
			        
			        while (itrpt)	{
			        	//view.log("STATE: " + state);
			        	//view.log("tvlworking: "+tvlWorking);
			        	//view.log("tvlDone: "+tvlDone);
			        	
						switch (state) {
						
						
							case 10:
								
								if (motioncompleted == 1 && tvlWorking == 0 ) state = 20;
							//	else if (motioncompleted == 0 && gaspd == 0 && tvlWorking == 1) state = 30;
							//	else if(sendToDashboard(robot, "programState", "STOPPED") == 1) state = 40;
								else state = 10;
								
								break;
								
							case 20:
							//	Thread.sleep(2000);
								if(gaspd > 0 ) {
									//Thread.sleep(2000);
									tvlWorking = 1; 								
									//Thread.sleep(2000);
								}
			
								//dir = !dir ;	
								
								state = 10;
									
								break;
								
						//	case 30:				
								
							////	senderCommand.appendLine("set_digital_out(1,False)");
							//	senderCommand.setAsSecondaryProgram();
							//	sender.sendScriptCommand(senderCommand);

							///	view.log("TVL DONE");
							//	sstop();
							//	tvlWorking = 0;
								//Thread.sleep(2000);
								
							//	state = 10;
							//	break;
					
								
							//case 40:
								
						//		itrpt = false;
			            	//	sstop();
			
			            	//	view.log( "motion STOPPED");
			            		
			            	//	state = 10;
			            		
			            	//	robot.close();
			            		
			            	//	break;
			
							}
					}
				
				}catch (Exception e) {
					e.printStackTrace();
				
					
				}
			}}).start();
			
	}
	*/
	public int sendToDashboard(RobotTester robot,String cmd, String match) {
		
    	int done = 0;
				
		            try {

	                    	Thread.sleep(500);
		                    robot.writeCommand(cmd);      //Send command
		                    //Thread.sleep(500);
		                    String resp = robot.nextInput(); //Read result

		                    StringBuilder wdbuilder = new StringBuilder();
		                    for (int i = 0; i<resp.length(); i++) {			               
		                    	char c = resp.charAt(i);
		                    	
		                    	wdbuilder.append(c);
		                    	//view.log( "RUN=" +  wdbuilder.toString() +"!!");
		                    	String st = wdbuilder.toString();
		                    	if (st.equals(match) ) {

		                    		done = 1;
		                    		break;
		                    		}
		                   }

		            } catch (Exception e) {
		                e.printStackTrace();
		            }

		            return done;
     		   
}

		
	
	//private SeventhaxisProgramNodeContribution getProgramNode() {
		
	//	return apiProvider.getProgramAPI().getInstallationNode(SeventhaxisInstallationNodeContribution.class);
		
	//}

	
	public KeyboardNumberInput<Double> getKeyboardForPositiveNumber() {
		KeyboardNumberInput<Double> keyboard = keyboardInputFactory.createPositiveDoubleKeypadInput();
		keyboard.setInitialValue(model.get(POSITIVE_DOUBLE, 0D));
		return keyboard;
	}
	
	public KeyboardNumberInput<Double> getKeyboardForPosition() {
		KeyboardNumberInput<Double> keyboard = keyboardInputFactory.createPositiveDoubleKeypadInput();
		keyboard.setInitialValue(model.get(POSITION_DOUBLE, 0D));
		return keyboard;
	}
	
	public KeyboardNumberInput<Double> getKeyboardForIndex() {
		KeyboardNumberInput<Double> keyboard = keyboardInputFactory.createPositiveDoubleKeypadInput();
		keyboard.setInitialValue(model.get(INDEX_DOUBLE, 0D));
		return keyboard;
	}
	
	
	private double getPositiveDouble() {
		//speed = 0.5 *26.910;
		//updatecspd();
		return model.get(POSITIVE_DOUBLE, 0.5D);
	}
	
	private double getPositionDouble() {
		dest =10*26910;
		return model.get(POSITION_DOUBLE, 10D);
	}
	

	public void goLeft() {
		
		direction = true;

	}
	
	public void goRight() {
		
		direction = false;

	}
	
	
	public void sMove(boolean dir) {
		
		if (dir  && motioncompleted == 1 ) {
			//view.log("DEST3:"+ dest);
			if ((lapos+dest) < 4294967295L ) go = dest + lapos;
			if ((lapos+dest) > 4294967295L ) go = (lapos+dest)-4294967295L;
			//view.log("DEST4:"+ dest + " " + lapos+dest);
			
			erefp(go);
		}
		
		else if (!dir && motioncompleted == 1 ) {
			
			//view.log("DEST1:"+ dest);
			if (lapos < dest) go = 4294967295L-(dest-lapos);
			if (lapos > dest) go = lapos - dest;
			//view.log("DEST2:"+ dest);
			
			erefp(go);
			
		}
		tvlWorking = 1;
		
		
	}
	
	public void disMove() {
		try {
			sstop();
			Thread.sleep(1000);
			
			sMove( direction) ;
			
		}catch (Exception e) {
		
		}
	}
	
	
	public void fwON() {
		
		perefs();
		//DigitalIO digitalOut1= iohelper.getSpecificDigitalIO("digital_out[1]");
		//digitalOut1.setValue(true);
	}
	
	public void rwON() {
		
		nerefs();
		//DigitalIO digitalOut1= iohelper.getSpecificDigitalIO("digital_out[1]");
		//digitalOut1.setValue(true);
	}
	
	public void sOFF() {
		
		 sstop();
		//DigitalIO digitalOut1= iohelper.getSpecificDigitalIO("digital_out[1]");
		//digitalOut1.setValue(false);
	}

	public void startudp() {
		
		if(enCobot) {
			sevenudp = new UdpCom();
			
			if(connection == false) connectudp();
		}
		

	}
	public void endudp() {
		
		if(enCobot) {
			
			 if(connection == true) disconnectudp();
			 sevenudp.dispose();
		}
	}
	
	public void startp() {
		
		 startpoint = lapos;//  Long.parseLong(currentposition.getText());
	}
	
	public void endp() {
		
		 endpoint = lapos;//Long.parseLong(currentposition.getText());
	}
	
	public void actionMove() {

			erefp(startpoint);
			erefp(endpoint);
	
		
	}
	
	public void singlePath() {
		
		ScriptSender sender = new ScriptSender();
		ScriptCommand senderCommand = new ScriptCommand("sendercommand");
		
		senderCommand.appendLine("set_digital_out(0,True)");
		senderCommand.setAsSecondaryProgram();
		sender.sendScriptCommand(senderCommand);
		
		single = true;
		continues = false;
		
	}
	
	public void continuePath() {
		
		ScriptSender sender = new ScriptSender();
		ScriptCommand senderCommand = new ScriptCommand("sendercommand");
		
		senderCommand.appendLine("set_digital_out(0,False)");
		senderCommand.setAsSecondaryProgram();
		sender.sendScriptCommand(senderCommand);
		
		single = false;
		continues = true;
		

		
	}
	
	
	private void Dataparser() {

		String data = sevenudp.getreceived().getText();
		byte[] byteArry = hexStringToByteArray(data);
		int length = byteArry.length;
		String rawdata = null;
		String speeddata;
		String positiondata;
		String rawadd = null;
		String apos ="0228";
		String aspd = "022C";
		String srl = "090E";
		byte[] temp = new byte[4];
		byte[] rdata = new byte[4];
		byte[] add = new byte[2];
		
		byte[] dec = new byte[2];
		byte[] frac = new byte[2];
		int idec = 0;
		String sfrac;
		double daspd = 0;
		double dfrac = 0;
		
		
		try {
			//view.log("LEN: " + length);
			
		if (length > 2){
			
			//System.arraycopy(byteArry, 9, rdata, 0, 4);
			System.arraycopy(byteArry, 7, add, 0, 2);
			//rawdata = byteArrayToHexString(rdata);  // string
			rawadd = byteArrayToHexString(add);  // string
			
			if (rawadd.equals(aspd)) {
				System.arraycopy(byteArry, 9, rdata, 0, 4);
				System.arraycopy(rdata, 2, dec, 0, 2); 
				
				BigInteger bigInt = new BigInteger(dec);
				idec = Math.abs(bigInt.intValue());			
				
				System.arraycopy(rdata, 0, frac, 0, 2); 
				sfrac = byteArrayToHexString(frac);
				//view.log("frac: " + sfrac);
				dfrac = 0;
				
				if(sfrac != null) {
					for (int i = 0; i < sfrac.length(); i++) {
					    char hexDigit = sfrac.charAt(i);
					    int digitValue;
	
					    if (hexDigit >= '0' && hexDigit <= '9') {
					        digitValue = hexDigit - '0';
					    } else if (hexDigit >= 'A' && hexDigit <= 'F') {
					        digitValue = 10 + (hexDigit - 'A');
					    } else if (hexDigit >= 'a' && hexDigit <= 'f') {
					        digitValue = 10 + (hexDigit - 'a');
					    } else {
					        // Handle invalid hexadecimal characters if necessary
					        throw new IllegalArgumentException("Invalid hexadecimal digit: " + hexDigit);
					    }
	
					    dfrac += digitValue * Math.pow(16, -(i + 1));
					}

				//view.log("speed: " + ffrac);
				}
				
				daspd = dfrac + idec;
				//view.log("daspd: " + daspd);
				gaspd = (double)(Math.round(daspd/26.910*100))/100;
				speeddata = Double.toString(gaspd);
				currentspeed.setText(speeddata);
				//view.log("speed: " + rawdata);
			
				
			}
			else if (rawadd.equals(apos)) {
				System.arraycopy(byteArry, 9, rdata, 0, 4);
				System.arraycopy(rdata, 2, temp, 0, 2); 
				System.arraycopy(rdata, 0, temp, 2, 2); 
				rawdata = byteArrayToHexString(temp);
				//view.log("hexdata: " + rawdata);
				lapos = Long.parseUnsignedLong(rawdata, 16);
				//view.log("long: " + lapos);
				Double dapos = (double)(Math.round((double)(lapos)/26910*100))/100;
				positiondata = Double.toString(dapos);
				currentposition.setText(positiondata);
			
				//view.log("position: " + rawdata);
				}
			else if (rawadd.equals(srl)) {
				System.arraycopy(byteArry, 9, rdata, 0, 2);
				System.arraycopy(rdata, 0, temp, 0, 1); 
				rawdata = byteArrayToHexString(temp);
				byte d = (byte)(temp[0]);//(rawdata, 16);
				//view.log("completed1: " + d  );
				d  = (byte)( (d & 0x04) >>2);
				motioncompleted = d;
				//view.log("motioncompleted: " + motioncompleted  );
				
			}
				
			
		}else {
			respData.setText(data);
			//view.log("rawdata: " + data);
		}
		
		}catch(NullPointerException e) {
			
		}

	}
	
	
	
	public String getcurretposition() {
		//currentposition.setEditable(false);
		//currentposition.setHorizontalAlignment(JTextField.LEFT);

		return currentposition.getText();//sevenudp.getreceived();
		
	}
	
	public String getcurretspeed() {
		//currentspeed.setEditable(false);
		//currentspeed.setHorizontalAlignment(JTextField.LEFT);
		
		//return currentspeed;//sevenudp.getreceived();
		return currentspeed.getText();//sevenudp.getreceived();
		
	}
	
	
	public void enNG4control() {
		enNG4control = true;
		enCobot = false;
		
		ScriptSender sender = new ScriptSender();
		ScriptCommand senderCommand = new ScriptCommand("sendercommand");
		
		senderCommand.appendLine("set_digital_out(1,True)");
		senderCommand.setAsSecondaryProgram();
		sender.sendScriptCommand(senderCommand);
		
		view.log( "enNG4control: " +  enNG4control );
	}
	
	public boolean getenCobot() {
		
		return enCobot;
	}
	
	public void enCobot() {
		enCobot = true;
		enNG4control = false;
		
		ScriptSender sender = new ScriptSender();
		ScriptCommand senderCommand = new ScriptCommand("sendercommand");
		
		senderCommand.appendLine("set_digital_out(1,False)");
		senderCommand.setAsSecondaryProgram();
		sender.sendScriptCommand(senderCommand);
		
		view.log( "enCobot: " +  enCobot );
	}
	
	
	public void startLeft() {
		dir = true;
		//view.log( "start Left: " +  travelenable );
	}
	
	public void startRight() {
		dir = false;
		//view.log( "start Right: " +  travelenable );
	}
	
	
	public KeyboardInputCallback<Double> getCallbackForPositiveNumber() {
		return new KeyboardInputCallback<Double>() {
			@Override
			public void onOk(Double value) {
				model.set(POSITIVE_DOUBLE, value);
				view.setPositiveDouble(value);
				view.log("Position set: " + value);
				
			}
		};
	}
	
	public KeyboardInputCallback<Double> currentspd() {
		return new KeyboardInputCallback<Double>() {
			@Override
			public void onOk(Double value) {
				model.set(POSITIVE_DOUBLE, value);
				view.setSpeedDouble(value);
				view.log("Speed set: " + value);
				//view.setPositiveDouble(value);
				speed = value *26.910;
				//updatecspd();
			}
		};
	}
	
	public KeyboardInputCallback<Double> despos() {
		return new KeyboardInputCallback<Double>() {
			@Override
			public void onOk(Double value) {
				model.set(POSITION_DOUBLE, value);
				view.setposDouble(value);
				view.log("move to position: " + value);
				//view.setPositiveDouble(value);
				dest = Math.round(value)*26910;
			}
		};
	}
	
	public KeyboardInputCallback<Double> desindex() {
		return new KeyboardInputCallback<Double>() {
			@Override
			public void onOk(Double value) {
				model.set(INDEX_DOUBLE, value);
				view.setindexDouble(value);
				view.log("move INDEX: " + value);
				indexp = (float)(value * 25.4 * 0.001);
			}
		};
	}

	private void updatecspd() {
		
		String hexString;
		
		hexString = (CSPD25 + floatFractionToHex(speed,5)+ String.format("%04X", (int)speed)) ;
		
		String checksum = calculateChecksum(hexString);

		sevenudp.sendHexData(1700, hexString + checksum);  //cspd
		
	}
	
	private void connectudp() {
		
		try {
				sevenudp.sendHexData(30689, "01");
				view.log("Sent: 30689" + " to " + "ip" + ":" + "01");
				connection = true;
				updateposition();
				//updatespeed();
				
			}catch (NullPointerException e) {
	            System.err.println("NullPointerException caught: " + e.getMessage());
			}

	}
	
	private void disconnectudp() {
		try {
				sevenudp.sendHexData(30689, "05");
				view.log("Sent: 30689" + " to " + "ip" + ":" + "05");
				connection = false;
			}catch (NullPointerException e) {
		        System.err.println("NullPointerException caught: " + e.getMessage());
			}
	}
	
	
	
	private void perefs(){
		
		try {

				String hexString = (EREFS25 + floatFractionToHex(speed,5)+ String.format("%04X", (int)speed)) ;
			
				String checksum = calculateChecksum(hexString);

				//view.log( hexString +  checksum );
				
				sevenudp.sendHexData(1700, hexString + checksum);  //erefs = 1000	

				sevenudp.sendHexData(1700, MODE_SE25); // mode se

				sevenudp.sendHexData(1700, UPD25);  //UPD

			
		}catch ( Exception e) {
			view.log( "exception!" );
			
		
		}	
	}
	
	private void nerefs(){
		
		try {
			String frac;
			
			if((speed-(int)speed) != 0)
				frac = String.format("%04X",(short)(~(Integer.parseInt(floatFractionToHex(speed,5).toString(),16))+1));
			else frac = "0000";
			
			String decm = String.format("%04X", (short)((~((int)speed))+1) );
			
			//view.log( "decm: " + decm);
				
				String hexString = (EREFS25 + frac + decm) ;

				
				String checksum = calculateChecksum(hexString);
		
				//view.log( hexString +  checksum );
				
				sevenudp.sendHexData(1700, hexString + checksum);  //erefs = 1000	
				
				sevenudp.sendHexData(1700, MODE_SE25); // mode se
	
				sevenudp.sendHexData(1700, UPD25);  //UPD
				
		//	}
		
		}catch ( Exception e) {
		
		}	
	}
	
	private void erefp(long num){

		try {
			byte[] temp = new byte[4];
			String data = String.format("%08X", num);
			byte[] byteArry = hexStringToByteArray(data);
			
			System.arraycopy(byteArry, 2, temp, 0, 2); 
			System.arraycopy(byteArry, 0, temp, 2, 2); 
			String sdata = byteArrayToHexString(temp);
			
			
				sevenudp.sendHexData(1700,"0801905909FF3F000039" ); // EXTREF 0	

				sevenudp.sendHexData(1700, MODE_PE25); // mode PE
				
				updatecspd();
				
				sevenudp.sendHexData(1700,"0801905A57FFFF00044C" ); // 
	
				sevenudp.sendHexData(1700, UPD25);  //UPD
				
				String hexString = ( EREFP25 +sdata) ;
				
				String checksum = calculateChecksum(hexString);
				
				sevenudp.sendHexData(1700, hexString+checksum); 
				
				//view.log( hexString +  checksum );

		
		}catch ( Exception e) {
		
		}	
	}

	public void updateposition() {
	
		new Thread (new Runnable() {
			
		@Override
		public void run() {
			
			while(connection) {
				
					sevenudp.sendHexData(1700, ASPD_REQ25); //?aspd
					
					Dataparser();
				
					sevenudp.sendHexData(1700, APOS_REQ25); //?apos
				
					Dataparser();
					
					sevenudp.sendHexData(1700, SRL_REQ25); //?srl
					
					Dataparser();
				
			
			}
		}}).start();

	}

	
	public void reset(){
		

			sevenudp.sendHexData(1700, RESET25);
	
	}
	
	public void sstop(){
		
			sevenudp.sendHexData(1700, STOP25);
	
	}
	
	
	//////////////////////////////////////////////
	
    public static String byteArrayToHexString(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X", b));
    }
    return sb.toString();
    }
	
	///////////////////////////////////////////////
	

	public  String floatFractionToHex(double num, int precision) {
		
        if (num >= 1 || num <= -1) {
            num = num - (int)num;
        }
        StringBuilder hexFraction = new StringBuilder();
        double fractionalPart = Math.abs(num);
        
        if(num != 0) {
	        for (int i = 0; i < precision; i++) {
	            fractionalPart *= 16;
	            int digit = (int) fractionalPart;
	            if (digit < 10) {
	                hexFraction.append(digit);
	            } else {
	                hexFraction.append((char) ('A' + digit - 10));
	            } 
	            fractionalPart -= digit;
	            // if (fractionalPart == 0) {
	            //    break;
	          //  }
	        }
	        
	     }else 
        	hexFraction.replace(0, 4, "00000");

        hexFraction.deleteCharAt(4);
        //view.log("fraction: "+ hexFraction.toString());
       
        return hexFraction.toString();
    }
	
	/////////////////////////////////
	
	
    public  byte[] hexStringToByteArray(String hexString) {
        int len = hexString.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(hexString.charAt(i), 16) << 4)
                    + Character.digit(hexString.charAt(i + 1), 16));
        }
        return data;
    }
    /////////////////////////////////////////////
    
    public  String calculateChecksum(String hexString) {
        byte[] bytes = hexStringToByteArray(hexString);
        int sum = 0;
        for (byte b : bytes) {
            sum += b & 0xFF; // Ensure positive value
        }
        return String.format("%02X", (byte) sum);
    }
	
	
	
	

}
