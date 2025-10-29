package com.wsi.seventhaxis.installation;

import java.awt.Dimension;

import com.wsi.seventhaxis.installation.Style;

public class V5Style extends Style {
	private static final Dimension INPUTFIELD_SIZE = new Dimension(200, 30);

	@Override
	public Dimension getInputfieldDimension() {
		return INPUTFIELD_SIZE;
	}
}
