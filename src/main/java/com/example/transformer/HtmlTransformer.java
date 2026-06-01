package com.example.transformer;

import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

import java.io.File;

/**
 * Performs XML to HTML transformation
 * using XSLT.
 */
public class HtmlTransformer {
    public void transform(String xmlPath,
                          String xslPath,
                          String htmlOutputPath) throws Exception {

        TransformerFactory factory = TransformerFactory.newInstance();

        Source xsl = new StreamSource(new File(xslPath));
        Source xml = new StreamSource(new File(xmlPath));

        Transformer transformer = factory.newTransformer(xsl);

        transformer.transform(
                xml,
                new StreamResult(new File(htmlOutputPath))
        );
    }
}
