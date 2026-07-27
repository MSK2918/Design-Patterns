package structural.adapter;

interface IReports {
    String getJsonData(String data);
}


/// Adaptee
class XmlDataProvider {
    public String getXmlData(String data) {
        System.out.println("2. Got Raw data : "+ data);

        System.out.println("3. Successfully converted Raw data to Xml");

        return "I am Xml data";
    }
}


/// adapter that will be a medium for IReports and XmlDataProvider
/// "is A" relation with IReports
/// "has A" relation with XmlDataProvider
class XmlDataProviderAdapter implements IReports {
    private final XmlDataProvider xmlDataProvider;

    XmlDataProviderAdapter(XmlDataProvider xmlDataProvider) {
        this.xmlDataProvider = xmlDataProvider;
    }

    @Override
    public String getJsonData(String data) {
        String xmlData = xmlDataProvider.getXmlData(data);
        System.out.println(xmlData);
        // convert xml data to json
        System.out.println("4. Converting data XML to JSON...");
        String jsonData = "I am JSON data";
        System.out.println(jsonData);
        System.out.println("5. Successfully converted Xml data to Json data");
        return jsonData;
    }
}

public class AdapterClient {

    public void getReport(IReports report, String rawData) {
        System.out.println("1. processing raw data and getting json data report...");
        report.getJsonData(rawData);
    }

}

/// execution steps
/**
 * / 1. create adaptee
 * XmlDataProvider xmlDataProvider = new XmlDataProvider();
 *
 * // 2. make adapter
 * IReports adapter = new XmlDataProviderAdapter(xmlDataProvider);
 *
 * // 3. give some raw data
 * String rawData = "I am Raw Data";
 *
 * // 4. Give raw data to client and get report in json data
 * AdapterClient adapterClient = new AdapterClient();
 *   adapterClient.getReport(adapter, rawData);
 */

