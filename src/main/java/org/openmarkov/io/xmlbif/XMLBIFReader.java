/*
 * Copyright 2011 CISIAD, UNED, Spain Licensed under the European Union Public
 * Licence, version 1.1 (EUPL) Unless required by applicable law, this code is
 * distributed on an "AS IS" basis, WITHOUT WARRANTIES OF ANY KIND.
 */

package org.openmarkov.io.xmlbif;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.jdom2.Element;
import org.openmarkov.core.exception.ParserException;
import org.openmarkov.core.io.ProbNetInfo;
import org.openmarkov.core.io.format.annotation.FormatType;
import org.openmarkov.core.model.network.NodeType;
import org.openmarkov.core.model.network.ProbNet;
import org.openmarkov.core.model.network.VariableType;
import org.openmarkov.core.model.network.potential.PotentialRole;
import org.openmarkov.core.model.network.potential.TablePotential;
import org.openmarkov.core.model.network.potential.plugin.PotentialManager;
import org.openmarkov.io.probmodel.PGMXReader;
import org.openmarkov.io.probmodel.strings.XMLTags;
import org.openmarkov.io.xmlbif.strings.XMLBIFTags;

/**
 * @author mluque
 */
/**
 * @author manolo
 *
 */
@FormatType(name = "XMLBIFReader", extension = "xml", description = "Weka", role = "Reader")
public class XMLBIFReader extends PGMXReader {

    @Override
	protected Element getRootPotentials(Element root) {
		return root;
	}

	@Override
	public ProbNetInfo loadProbNetInfo(Element root, String netName) throws ParserException {
    	ProbNet probNet;
    	
    	probNet = getProbNet(root, netName);
        return new ProbNetInfo(probNet, null);
	}

    @Override
	protected String getStringTagNetwork() {
		// TODO Auto-generated method stub
		return XMLBIFTags.NETWORK.toString();
	}

    @Override
	protected ProbNet initializeProbNet(Element xMLProbNet, String netName) throws ParserException {
    	return new ProbNet();
	}


	@Override
	protected Element getRootContainsVariables(Element rootNetwork) {
		return rootNetwork;
	}


	@Override
	protected List<Element> getVariablesElements(Element xmlVariablesRoot) {
		return xmlVariablesRoot.getChildren(XMLBIFTags.VARIABLE.toString());
	}

	@Override
	protected List<Element> getPotentialsElements(Element xmlPotentialsRoot) {
		
		return xmlPotentialsRoot.getChildren(XMLBIFTags.DEFINITION.toString());
	}

	@Override
	protected PotentialRole getPotentialRole(Element xmlPotential) {
		return PotentialRole.CONDITIONAL_PROBABILITY;
	}

	@Override
	protected void getNetworkAdvancedInformation(Element xMLProbNet, ProbNet probNet, String netName,
			Map<String, ProbNet> classes) throws ParserException {
		
	}

	@Override
	protected String getStringXMLPotentialType(Element xmlPotential) {
		return PotentialManager.getPotentialName(TablePotential.class);
	}

	@Override
	protected void getLinks(Element root, ProbNet probNet) throws ParserException {
		// TODO
	}

	
	@Override
	protected VariableType getXMLVariableType(Element variableElement) {
		return VariableType.FINITE_STATES;
	}

	@Override
	protected Element getXMLRootPotentialVariables(Element xmlPotential) {
		return xmlPotential;
	}

	@Override
	protected List<Element> getPotentialVariablesElements(Element xmlRootVariables) {
		ArrayList<Element> elements;
		
		elements = new ArrayList<>();
		elements.add(xmlRootVariables.getChild(XMLBIFTags.FOR.toString()));
		elements.addAll(xmlRootVariables.getChildren(XMLBIFTags.GIVEN.toString()));
		return elements;
	}

	@Override
	protected String getPotentialVariableName(Element element) {
		return element.getText();
	}

	@Override
	protected Element getXMLRootTable(Element xmlPotential) {
		return xmlPotential.getChild(XMLBIFTags.TABLE.toString());
	}

	/* (non-Javadoc)
	 * @see org.openmarkov.io.probmodel.PGMXReader#getXMLNodeType(org.jdom2.Element)
	 * In this moment we only consider chance variables (TYPE="nature"). However, the format specification also includes
	 * decision and utility nodes.
	 */
	@Override
	protected NodeType getXMLNodeType(Element variableElement) {
		return NodeType.CHANCE;
	}

	@Override
	protected String getVariableName(Element variableElement) {
		return variableElement.getChild(XMLBIFTags.NAME.toString()).getText();
	}

	@Override
	protected Element getXMLRootStates(Element variableElement) {
		return variableElement;
	}

	@Override
	protected List<Element> getStatesElements(Element rootStates) {
		return rootStates.getChildren(XMLBIFTags.OUTCOME.toString());
	}

	@Override
	protected String getStateName(Element stateElement) {
		return stateElement.getText();
	}
	
	

	/*@Override
	protected void loadVariableAdvancedInformation(Element variableElement, ProbNet probNet,
			VariableType variableType, NodeType nodeType, String variableName) throws ParserException {
		// TODO 
	}*/

 }