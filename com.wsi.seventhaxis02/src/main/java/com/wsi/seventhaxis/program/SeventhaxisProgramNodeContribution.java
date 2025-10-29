package com.wsi.seventhaxis.program;

import com.wsi.seventhaxis.installation.SeventhaxisInstallationNodeContribution;
import com.ur.urcap.api.contribution.ProgramNodeContribution;
import com.ur.urcap.api.contribution.program.ProgramAPIProvider;
import com.ur.urcap.api.domain.data.DataModel;
import com.ur.urcap.api.domain.script.ScriptWriter;
import com.ur.urcap.api.domain.undoredo.UndoRedoManager;


public class SeventhaxisProgramNodeContribution implements ProgramNodeContribution {
	
	private final ProgramAPIProvider apiProvider;
	private final SeventhaxisProgramNodeView view;
	private final DataModel model;
	private final UndoRedoManager undoRedoManager;
	private boolean enable;
	//private final InstallationAPIProvider instapiProvider;
	
	public SeventhaxisProgramNodeContribution(ProgramAPIProvider apiProvider, SeventhaxisProgramNodeView view,
			DataModel model) {
		
		//apiProvider = (ProgramAPIProvider) apiProvider.getProgramAPI();
		this.apiProvider = apiProvider;
		this.view = view;
		this.model = model;
		this.undoRedoManager = this.apiProvider.getProgramAPI().getUndoRedoManager();

	}

	@Override
	public void openView() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void closeView() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String getTitle() {
		// TODO Auto-generated method stub
		return "Seventh Axis";
	}

	@Override
	public boolean isDefined() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public void generateScript(ScriptWriter writer) {
		// TODO Auto-generated method stub
		getInstallationNode().getenable(enable);
		
	}
	
	private SeventhaxisInstallationNodeContribution getInstallationNode() {
		return apiProvider.getProgramAPI().getInstallationNode(SeventhaxisInstallationNodeContribution.class);
	}
	
	public void enable() {
		enable = true;
		
	}
	
	public void disable() {
		enable = false;
		
	}

}
