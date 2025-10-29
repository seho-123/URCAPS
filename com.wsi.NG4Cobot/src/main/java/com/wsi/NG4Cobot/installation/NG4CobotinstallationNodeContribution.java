package com.wsi.NG4Cobot.installation;

import javax.swing.Timer;

import java.math.BigInteger;

import java.security.MessageDigest;

import javax.swing.JTextArea;
import javax.swing.JTextField;

import com.ur.urcap.api.contribution.InstallationNodeContribution;
import com.ur.urcap.api.contribution.installation.CreationContext;
import com.ur.urcap.api.contribution.installation.InstallationAPIProvider;
import com.ur.urcap.api.contribution.installation.swing.SwingInstallationNodeView;
import com.ur.urcap.api.domain.data.DataModel;
import com.ur.urcap.api.domain.io.DigitalIO;
import com.ur.urcap.api.domain.script.ScriptWriter;
import com.ur.urcap.api.domain.userinteraction.inputvalidation.InputValidationFactory;
import com.ur.urcap.api.domain.userinteraction.keyboard.KeyboardInputCallback;
import com.ur.urcap.api.domain.userinteraction.keyboard.KeyboardInputFactory;
import com.ur.urcap.api.domain.userinteraction.keyboard.KeyboardNumberInput;
import com.wsi.NG4Cobot.installation.UdpCom;
import com.wsi.NG4Cobot.program.ScriptCommand;
import com.wsi.NG4Cobot.program.ScriptExporter;
import com.wsi.NG4Cobot.program.ScriptSender;


public class NG4CobotinstallationNodeContribution implements InstallationNodeContribution  {
	
	private static final String POSITIVE_DOUBLE = "PositiveDouble";
	private static final String POSITION_DOUBLE = "PositionDouble";
	
	///// CMD for id #1 ///////
	private static final String EREFS = "08001024A8";
	private static final String EREFP = "08001024A8";
	private static final String MODE_PE = "0800105909BFC0870080";
	private static final String MODE_SE = "0800105909B3C0830070";
	private static final String CSPD = "08001024A0";
	private static final String UPD = "04001001081D"; 
	private static final String APOS_REQ = "080010B00500A1022898"; 
	private static final String ASPD_REQ = "080010B00500A1022C9C"; 
	private static final String RESET = "04001004021A"; 
	private static final String STOP = "04001001C4D9";
	
	private final NG4CobotInstallationNodeView view;
	private final DataModel model;
	private final InputValidationFactory validatorFactory;
	private final KeyboardInputFactory keyboardInputFactory;
	private MessageDigest messageDigest;
	private final IOHelper iohelper;  
	//private UdpCom sevenudp = new UdpCom(); 
	private double speed = 0;
	private long dest = 0;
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
	private boolean installationenable = true;
	//private static final String HOST = "192,168,170,11";
	//private static final int PORT = 30548;
	
	private JTextField actCurrent = new JTextField();
	private JTextField AHC_Current = new JTextField();
	private JTextField OSC_Excur = new JTextField();
	private JTextField OSC_Amplit = new JTextField();
	private JTextField IND_Dist = new JTextField();
	private JTextField TVL_Speed = new JTextField();	
	private String st;
	
	
	public NG4CobotinstallationNodeContribution(
			InstallationAPIProvider apiProvider,
			NG4CobotInstallationNodeView view,
	        DataModel model
    
			) {
		
		this.view = view;
		this.model = model;
		this.keyboardInputFactory = apiProvider.getUserInterfaceAPI().getUserInteraction().getKeyboardInputFactory();
		this.validatorFactory = apiProvider.getUserInterfaceAPI().getUserInteraction().getInputValidationFactory();
		//this.iohelper = new IOHelper(context.getAPIProvider().getApplicationAPI().getIOModel());
		this.iohelper = new IOHelper(apiProvider.getInstallationAPI().getIOModel());
		//this.ioHelper = new IOHelper(context.getAPIProvider().getApplicationAPI().getIOModel()); //initialization
		
		this.sendDataField = new JTextField();
		this.receivedDataField = new JTextField(30);
		 
	}

	@Override
	public void openView() {

		view.setPositiveDouble(getPositiveDouble());
		view.setSpeedDouble(getPositiveDouble());
		view.setposDouble(getPositionDouble());

		
	}

	@Override
	public void closeView() {
		
		
	}

	@Override
	public void generateScript(ScriptWriter writer) {
		
	//	if (installationenable) {
			if (connection == false) connectudp();
	//	}
		
	}
	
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
	
	
	private double getPositiveDouble() {
		return model.get(POSITIVE_DOUBLE, 0D);
	}
	
	private double getPositionDouble() {
		return model.get(POSITION_DOUBLE, 0D);
	}
	
/*	
	public void sMove() {
		
		erefp(dest);
		//DigitalIO digitalOut1= iohelper.getSpecificDigitalIO("digital_out[1]");
		//digitalOut1.setValue(true);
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
*/
	public void startudp() {
		
		//if (installationenable) {
			if (connection == false) connectudp();
	//	}
		
	
	}
	public void endudp() {
		disconnectudp();
	}
/*	
	public void startp() {
		startpoint = Long.parseLong(currentposition.getText());
	}
	
	public void endp() {
		endpoint = Long.parseLong(currentposition.getText());
	}
	
	public void actionMove() {
		erefp(startpoint);
		erefp(endpoint);
		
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
			
			System.arraycopy(byteArry, 9, rdata, 0, 4);
			System.arraycopy(byteArry, 7, add, 0, 2);
			//rawdata = byteArrayToHexString(rdata);  // string
			rawadd = byteArrayToHexString(add);  // string
			
			if (rawadd.equals(aspd)) {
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
				Double daspd2 = (double)(Math.round(daspd/26.910*100))/100;
				speeddata = Double.toString(daspd2);
				currentspeed.setText(speeddata);
				//view.log("speed: " + rawdata);
			
				
			}
			else if (rawadd.equals(apos)) {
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
				
			
		}else {
			respData.setText(data);
			//view.log("rawdata: " + data);
		}
		
		}catch(NullPointerException e) {
			
		}

	}
	*/
	
	
	public JTextField getcurretposition() {
		//currentposition.setEditable(false);
		//currentposition.setHorizontalAlignment(JTextField.LEFT);

		return currentposition;//sevenudp.getreceived();
		
	}
	
	public JTextField getcurretspeed() {
		//currentspeed.setEditable(false);
		//currentspeed.setHorizontalAlignment(JTextField.LEFT);
		
		return currentspeed;//sevenudp.getreceived();
		
	}
	/*
	public void enable() {
		installationenable = true;
		view.log( "Enable: " +  installationenable );
	}
	
	public void disable() {
		installationenable = false;
		view.log( "Enable: " +  installationenable );
	}
	*/
	/*
	public KeyboardInputCallback<Double> currentspd() {
		return new KeyboardInputCallback<Double>() {
			@Override
			public void onOk(Double value) {
				model.set(POSITIVE_DOUBLE, value);
				view.setSpeedDouble(value);
				view.log("Speed set: " + value);
				//view.setPositiveDouble(value);
				speed = value *26.910;
				updatecspd();
			}
		};
	}
	*/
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
/*
	private void updatecspd() {
		
		String hexString = (CSPD + floatFractionToHex(speed,5)+ String.format("%04X", (int)speed)) ;
		//String hexString = ("08019024A0"+ floatFractionToHex(speed,5)+ String.format("%04X", (int)speed)) ;
		String checksum = calculateChecksum(hexString);

		view.log( hexString +  checksum );
		
		sevenudp.sendHexData(1700, hexString + checksum);  //cspd
		
	}
	*/
	private void connectudp() {
		
		try {
				//sevenudp.sendHexData(30689, "01");
				view.log("NG4 connected");
				connection = true;
				//updateposition();	
				updateparam();
			
				
			}catch (NullPointerException e) {
	            System.err.println("NullPointerException caught: " + e.getMessage());
			}

	}
	
	private void disconnectudp() {
		try {
				//sevenudp.sendHexData(30689, "05");
				view.log("NG4 disconnected");
				connection = false;
			}catch (NullPointerException e) {
		        System.err.println("NullPointerException caught: " + e.getMessage());
			}
	}
	
	
	/*	
	private void perefs(){
		
		try {

			String hexString = (EREFS + floatFractionToHex(speed,5)+ String.format("%04X", (int)speed)) ;
			//String hexString = ("08019024A8"+ floatFractionToHex(speed,5)+ String.format("%04X", (int)speed)) ;
			String checksum = calculateChecksum(hexString);

			view.log( hexString +  checksum );
			
			sevenudp.sendHexData(1700, hexString + checksum);  //erefs = 1000	
			
			//sevenudp.sendHexData(1700, "08019024A800000064C9");  //erefs = 100
			//Thread.sleep(1000);
			//sevenudp.sendHexData(1700, "0800A024A8" + Double.toHexString(speed) + "D8");
			sevenudp.sendHexData(1700, MODE_SE); // mode se
			//sevenudp.sendHexData(1700, "0801905909B3C08300F1"); // mode se
			//Thread.sleep(1000);
			sevenudp.sendHexData(1700, UPD);  //UPD
			//sevenudp.sendHexData(1700, "04019001089E");  //UPD
			//Thread.sleep(1000);
			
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
			
			String hexString = (EREFS + frac + decm) ;

			//String hexString = ("08019024A8"+frac+ decm) ;
			
			String checksum = calculateChecksum(hexString);
	
			view.log( hexString +  checksum );
			
			sevenudp.sendHexData(1700, hexString + checksum);  //erefs = 1000	
			
			//Thread.sleep(1000);
			//sevenudp.sendHexData(1700, "0800A024A8" + Double.toHexString(speed) + "D8");
			sevenudp.sendHexData(1700, MODE_SE); // mode se
			//Thread.sleep(1000);
			sevenudp.sendHexData(1700, UPD);  //UPD
			//sevenudp.sendHexData(1700, "04019001089E");  //UPD
			//Thread.sleep(1000);
		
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
			
			String hexString = ( EREFP +sdata) ;
			//String hexString = ("08019024A8"+sdata) ;
			String checksum = calculateChecksum(hexString);
			
			sevenudp.sendHexData(1700, hexString+checksum); 
			
			view.log( hexString +  checksum );
			
			//sevenudp.sendHexData(1700, "08019024A84240000FF6");  //erefp = 1000000
	
			//sevenudp.sendHexData(1700, "0800A024A8" + Double.toHexString(speed) + "D8");
			sevenudp.sendHexData(1700, MODE_PE); // mode PE
			//sevenudp.sendHexData(1700, "0801905909BFC0870001"); // mode PE
			//Thread.sleep(1000);
			sevenudp.sendHexData(1700, UPD);  //UPD
			//sevenudp.sendHexData(1700, "04019001089E");  //UPD
			//Thread.sleep(1000);
		
		}catch ( Exception e) {
		
		}	
	}
	
	public void updateposition() {
		
	
		new Thread (new Runnable() {
			
		@Override
		public void run() {
			try {
			
			while(connection) {
				
				Thread.sleep(500);
				
				sevenudp.sendHexData(1700, ASPD_REQ); //?aspd
				//sevenudp.sendHexData(1700, "080190B00500A1022C1D"); //?aspd
				Dataparser();
			
				sevenudp.sendHexData(1700, APOS_REQ); //?apos
				//sevenudp.sendHexData(1700, "080190B00500A1022819"); //?apos
				Dataparser();
								

			
			}
			
			}catch ( Exception e) {
				
			}
			
		}}).start();
		


	}
	*/
	public void updateparam() {
		
		new Thread (new Runnable() {
			
		@Override
		public void run() {
			try {
			
			while(connection) {
				
				ScriptExporter export = new ScriptExporter();
				ScriptCommand commandString = new ScriptCommand("commandString"); 
				commandString.setAsSecondaryProgram();
				
				ScriptExporter export1 = new ScriptExporter();
				ScriptCommand commandString1 = new ScriptCommand("commandString1"); 
				commandString1.setAsSecondaryProgram();
				
				ScriptExporter export2 = new ScriptExporter();
				ScriptCommand commandString2 = new ScriptCommand("commandString2"); 
				commandString2.setAsSecondaryProgram();
				
				ScriptExporter export3 = new ScriptExporter();
				ScriptCommand commandString3 = new ScriptCommand("commandString3"); 
				commandString3.setAsSecondaryProgram();
				
				ScriptExporter export4 = new ScriptExporter();
				ScriptCommand commandString4 = new ScriptCommand("commandString4"); 
				commandString4.setAsSecondaryProgram();
				
				ScriptExporter export5 = new ScriptExporter();
				ScriptCommand commandString5 = new ScriptCommand("commandString5"); 
				commandString5.setAsSecondaryProgram();
				
				
				commandString.appendLine("ActCurrent = 	read_output_float_register(0)");
				actCurrent.setText( export.exportStringFromURScript(commandString,"ActCurrent"));
				
				commandString1.appendLine("AHC_Current = read_output_float_register(1)");
				AHC_Current.setText( export1.exportStringFromURScript(commandString1,"AHC_Current"));			
				
				commandString2.appendLine("OSC_Excur = 	read_output_float_register(2)");
				OSC_Excur.setText(export2.exportStringFromURScript(commandString2,"OSC_Excur"));
				
				commandString3.appendLine("OSC_Amplit = read_output_float_register(3)");
				OSC_Amplit.setText(export3.exportStringFromURScript(commandString3,"OSC_Amplit"));
				
				commandString4.appendLine("IND_Dist = read_output_float_register(4)");
				IND_Dist.setText( export4.exportStringFromURScript(commandString4,"IND_Dist"));
				
				commandString5.appendLine("TVL_Speed = read_output_float_register(5)");
				TVL_Speed.setText( export5.exportStringFromURScript(commandString5,"TVL_Speed"));	
						
				
			}
			}catch ( Exception e) {
				
			}
			
		}}).start();
		
	}
	
	public JTextField getActcurrent() {
		
		return actCurrent;
		
	}
	
	public JTextField getAHCcurrent() {
		
		return AHC_Current;
	}
	
	public JTextField getOSCExcur() {
		
		return OSC_Excur;
	}

	public JTextField getOSCAmplit() {
		
		return OSC_Amplit;
	}
	
	public JTextField getINDDist() {
		
		return IND_Dist;
	}
	
	public JTextField getTVLSpeed() {
		
		return TVL_Speed;
	}
	
	
	public void reset(){
		
		//sevenudp.sendHexData(1700, RESET);
		actCurrent.setText( "0");
		
		
		AHC_Current.setText("0");			
		
		
		OSC_Excur.setText("0");
		
		
		OSC_Amplit.setText("0");
		
		
		IND_Dist.setText("0");
		
	
		TVL_Speed.setText("0");	
	
	}
	/*	
	public void sstop(){
		
		sevenudp.sendHexData(1700, STOP);
	
	}
	*/
	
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
