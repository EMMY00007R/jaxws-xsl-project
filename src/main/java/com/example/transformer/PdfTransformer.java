package com.example.transformer;

import org.apache.fop.apps.FOUserAgent;
import org.apache.fop.apps.Fop;
import org.apache.fop.apps.FopFactory;
import org.apache.fop.apps.MimeConstants;

import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.sax.SAXResult;
import javax.xml.transform.stream.StreamSource;

import java.io.File;
import java.io.OutputStream;
import java.nio.file.Files;

/**
 * Performs XML to PDF transformation
 * using XSL-FO and Apache FOP.
 */
public class PdfTransformer {
    public void transform(String xmlPath,
                          String xslFoPath,
                          String pdfOutputPath) throws Exception {

        FopFactory fopFactory =
                FopFactory.newInstance(new File(".").toURI());

        FOUserAgent foUserAgent = fopFactory.newFOUserAgent();

        try (OutputStream outputStream =
                     Files.newOutputStream(new File(pdfOutputPath).toPath())) {

            Fop fop = fopFactory.newFop(
                    MimeConstants.MIME_PDF,
                    foUserAgent,
                    outputStream
            );

            TransformerFactory factory = TransformerFactory.newInstance();
            Transformer transformer = factory.newTransformer(
                    new StreamSource(new File(xslFoPath))
            );

            Source source = new StreamSource(new File(xmlPath));
            Result result = new SAXResult(fop.getDefaultHandler());

            transformer.transform(source, result);
        }
    }
}
