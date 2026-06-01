<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:template match="/">
        <html>
            <body>
                <h1>Student Information</h1>

                <p>
                    <b>Name:</b>
                    <xsl:value-of select="student/firstName"/>
                    <xsl:text> </xsl:text>
                    <xsl:value-of select="student/lastName"/>
                </p>

                <table border="1">
                    <tr>
                        <th>Subject</th>
                        <th>Credits</th>
                    </tr>

                    <xsl:for-each select="student/subjects/subject">
                        <tr>
                            <td>
                                <xsl:value-of select="name"/>
                            </td>
                            <td>
                                <xsl:value-of select="credits"/>
                            </td>
                        </tr>
                    </xsl:for-each>

                </table>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
