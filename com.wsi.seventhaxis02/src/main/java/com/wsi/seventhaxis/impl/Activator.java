package com.wsi.seventhaxis.impl;

import com.wsi.seventhaxis.installation.SeventhaxisInstallationNodeService;
import com.wsi.seventhaxis.program.SeventhaxisProgramNodeService;

import com.ur.urcap.api.contribution.installation.swing.SwingInstallationNodeService;
import com.ur.urcap.api.contribution.program.swing.SwingProgramNodeService;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;



/**
 * Hello world activator for the OSGi bundle URCAPS contribution
 *
 */
public class Activator implements BundleActivator {
	@Override
	public void start(BundleContext bundleContext) throws Exception {
		
		System.out.println("Seventh Axis");
		
		bundleContext.registerService(SwingInstallationNodeService.class,  new SeventhaxisInstallationNodeService(), null);
		bundleContext.registerService(SwingProgramNodeService.class, new SeventhaxisProgramNodeService(), null);
	}

	@Override
	public void stop(BundleContext bundleContext) throws Exception {
		System.out.println("Activator says Goodbye World!");
	}
}

