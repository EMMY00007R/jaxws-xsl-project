<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:fo="http://www.w3.org/1999/XSL/Format">

    <xsl:template match="/">

        <fo:root>

            <fo:layout-master-set>
                <fo:simple-page-master master-name="A4"
                                       page-width="21cm"
                                       page-height="29.7cm"
                                       margin="2cm">
                    <fo:region-body/>
                </fo:simple-page-master>
            </fo:layout-master-set>

            <fo:page-sequence master-reference="A4">
                <fo:flow flow-name="xsl-region-body">

                    <fo:block font-size="18pt"
                              font-weight="bold"
                              margin-bottom="20pt">
                        Student Information
                    </fo:block>

                    <xsl:for-each select="student/subjects/subject">
                        <fo:block>
                            <xsl:value-of select="name"/>
                        </fo:block>
                    </xsl:for-each>

                </fo:flow>
            </fo:page-sequence>

        </fo:root>

    </xsl:template>
</xsl:stylesheet>
