/*import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.googleapis.auth.oauth2.GoogleCredential;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.DriveScopes;
import com.google.api.services.drive.model.File;
import com.google.api.services.drive.model.FileList;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.SheetsScopes;
import com.google.api.services.sheets.v4.model.ValueRange;

import java.io.FileInputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GoogleFormFetcher {
    private static final String APPLICATION_NAME = "Google Form Fetcher";
    private static final JsonFactory JSON_FACTORY = JacksonFactory.getDefaultInstance();
    private static final String RANGE = "A1:Z";
    private static final String SERVICE_ACCOUNT_FILE = "C:\\Users\\darkm\\IdeaProjects\\PsychologyTest\\src\\main\\java\\tokyo-equator-449421-a1-2d141a95cde6.json";

    public static void main(String[] args) {
        try {
            List<String> spreadsheetUrls = fetchSpreadsheetUrls();

            if (spreadsheetUrls.isEmpty()) {
                System.out.println("No spreadsheets found.");
            } else {
                System.out.println("Fetched Spreadsheet URLs:");
                for (String url : spreadsheetUrls) {
                    System.out.println(url);
                }

                // If you want to fetch responses for each spreadsheet, you can do this:
                for (String url : spreadsheetUrls) {
                    String spreadsheetId = extractSpreadsheetId(url);
                    System.out.println("Extracted Spreadsheet ID: " + spreadsheetId);
                    List<List<Object>> responses = fetchGoogleFormResponses(spreadsheetId);
                    if (responses == null || responses.isEmpty()) {
                        System.out.println("No responses found for spreadsheet ID: " + spreadsheetId);
                    } else {
                        System.out.println("Google Form Responses for Spreadsheet ID " + spreadsheetId + ":");
                        for (List<Object> row : responses) {
                            System.out.println(row);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Credential getCredentials() throws IOException {
        return GoogleCredential.fromStream(new FileInputStream(SERVICE_ACCOUNT_FILE))
                .createScoped(List.of(DriveScopes.DRIVE_READONLY, SheetsScopes.SPREADSHEETS_READONLY));
    }

    private static List<String> fetchSpreadsheetUrls() throws GeneralSecurityException, IOException {
        Drive driveService = new Drive.Builder(
                GoogleNetHttpTransport.newTrustedTransport(), JSON_FACTORY, getCredentials())
                .setApplicationName(APPLICATION_NAME)
                .build();

        List<String> spreadsheetUrls = new ArrayList<>();
        String pageToken = null;

        do {
            FileList result = driveService.files().list()
                    .setQ("mimeType='application/vnd.google-apps.spreadsheet'")  // Only get spreadsheets
                    .setFields("files(id, name, webViewLink), nextPageToken")  // Include pagination token in response
                    .setPageToken(pageToken)  // Set the page token to continue fetching pages
                    .execute();

            List<File> files = result.getFiles();
            if (files != null && !files.isEmpty()) {
                for (File file : files) {
                    System.out.println("Spreadsheet URL: " + file.getWebViewLink());  // Debugging: print URLs
                    spreadsheetUrls.add(file.getWebViewLink());
                }
            } else {
                System.out.println("No spreadsheets found in this page.");
            }

            // Debugging: Print the pageToken for each page of results
            if (result.getNextPageToken() != null) {
                System.out.println("Next page token: " + result.getNextPageToken());
            }

            // Update pageToken for the next request, if there is another page
            pageToken = result.getNextPageToken();

        } while (pageToken != null);  // Continue fetching until no more pages

        // Debugging: Output total number of URLs found
        System.out.println("Total Spreadsheets Found: " + spreadsheetUrls.size());
        return spreadsheetUrls;
    }



    private static String extractSpreadsheetId(String url) {
        String regex = "/spreadsheets/d/([a-zA-Z0-9-_]+)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(url);

        if (matcher.find()) {
            return matcher.group(1);
        } else {
            throw new IllegalArgumentException("Invalid Google Sheets URL");
        }
    }

    private static List<List<Object>> fetchGoogleFormResponses(String spreadsheetId) throws GeneralSecurityException, IOException {
        Sheets sheetsService = new Sheets.Builder(
                GoogleNetHttpTransport.newTrustedTransport(), JSON_FACTORY, getCredentials())
                .setApplicationName(APPLICATION_NAME)
                .build();

        ValueRange response = sheetsService.spreadsheets().values().get(spreadsheetId, RANGE).execute();
        return response.getValues();
    }
}*/
