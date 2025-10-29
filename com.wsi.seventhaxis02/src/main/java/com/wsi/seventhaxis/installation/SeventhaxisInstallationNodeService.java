package com.wsi.seventhaxis.installation;

import java.io.InputStream;
import java.util.Locale;

import com.wsi.seventhaxis.installation.*;
//import com.wsi.SeventhaxisInstallationNodeView;
//import com.seho.thermoSpray.impl.V3Style;
//import com.seho.thermoSpray.impl.V5Style;
import com.ur.urcap.api.contribution.InstallationNodeContribution;
import com.ur.urcap.api.contribution.InstallationNodeService;
import com.ur.urcap.api.contribution.ViewAPIProvider;
import com.ur.urcap.api.contribution.installation.ContributionConfiguration;
import com.ur.urcap.api.contribution.installation.CreationContext;
import com.ur.urcap.api.contribution.installation.InstallationAPIProvider;
import com.ur.urcap.api.contribution.installation.swing.SwingInstallationNodeService;
import com.ur.urcap.api.contribution.installation.swing.SwingInstallationNodeView;
import com.ur.urcap.api.domain.SystemAPI;
import com.ur.urcap.api.domain.URCapAPI;
import com.ur.urcap.api.domain.data.DataModel;
//import com.ur.urcap.examples.createfeature.internal.installation.CreateFeatureInstallationNodeContribution;
//import com.wsi.seventhaxis.program.SeventhaxisProgramNodeView;

public class SeventhaxisInstallationNodeService implements SwingInstallationNodeService<SeventhaxisInstallationNodeContribution, SeventhaxisInstallationNodeView >{
	
	@Override
	public void configureContribution(ContributionConfiguration configuration) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String getTitle(Locale locale) {
		// TODO Auto-generated method stub
		return "Seventh Axis";
	}

	@Override
	public SeventhaxisInstallationNodeView createView(ViewAPIProvider apiProvider) {
		// TODO Auto-generated method stub
		SystemAPI systemAPI = apiProvider.getSystemAPI();
		Style style = systemAPI.getSoftwareVersion().getMajorVersion() >= 5 ? new V5Style() : new V3Style();
		return new SeventhaxisInstallationNodeView(style);
	}

	@Override
	public SeventhaxisInstallationNodeContribution createInstallationNode(
			InstallationAPIProvider apiProvider,
			SeventhaxisInstallationNodeView view, 
			DataModel model, 
			CreationContext context) {
		// TODO Auto-generated method stub
		return new SeventhaxisInstallationNodeContribution(apiProvider, view,model);
	}





}
