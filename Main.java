// YOUR NAME: Rafael Castro
// COLLABORATORS: 
// DATE: 6/30/26

public class Main {
    //ASCII art credit: http://www.oocities.org/spunk1111/bodypart.htm
    static final String ASCII_ART_0 = "    .----.    .----.  ",
            ASCII_ART_1 = "   (  --  \\  /  --  )",
            ASCII_ART_2 = "          |  |        ",
            ASCII_ART_3 = "         _/  \\_      ",
            ASCII_ART_4 = "        (_    _)      ",
            ASCII_ART_5 = "     ,    `--`    ,   ",
            ASCII_ART_6 = "     \\'-.______.-'/  ",
            ASCII_ART_7 = "      \\          /   ",
            ASCII_ART_8 = "       '.--..--.'     ",
            ASCII_ART_9 = "         `\"\"\"\"\"` ",
            ASCII_CREDIT = "   ascii art by: jgs    ";

    static final String TITLE_USA = "UNITED STATES OF AMERICA",
            TITLE_EAC = "EMPLOYMENT AUTHORIZATION CARD";
    static final String LABEL_SURNAME = "Surname", LABEL_GIVEN_NAME = "Given Name", LABEL_USCIS_NUM = "USCIS#",
            LABEL_CATEGORY = "Category", LABEL_CARD_NUM = "Card#", LABEL_BIRTH_COUNTRY = "Country of Birth",
            LABEL_TERMS_CONDITIONS = "Terms and Conditions", LABEL_BIRTH_DATE = "Date of Birth",
            LABEL_SEX = "Sex", LABEL_VALID_DATE = "Valid From:", LABEL_EXPIRE_DATE = "Card Expires:",
            LABEL_REENTRY_DISCLAIMER = "NOT VALID FOR REENTRY TO U.S.";

    public static void main(String[] args) {
        //DECLARATION SECTION
        //complete fields
        String surname, givenName, category, cardNum, birthCountry, termsAndConditions;
        char sex;

        //parts of fields
        String birthMonth;
        int uscisNum1, uscisNum2, uscisNum3, birthDay, birthYear,
                validDay, validMonth, validYear, expireMonth, expireDay, expireYear;

        //extra vars to help with formatting of Strings (not raw data like above vars)
        String uscisNum, dateOfBirth, validDate, expireDate;

        //INITIALIZATION SECTION
        surname = UtilityBelt.readString( "Enter Surname:", 1, 50);
        givenName = UtilityBelt.readString( "Enter Given name:", 1, 50);
        uscisNum1 = UtilityBelt.readInt( "Enter First Set of USCIS Number:",0,999);
        uscisNum2 = UtilityBelt.readInt( "Enter Second Set of USCIS Number:", 0,999);
        uscisNum3 = UtilityBelt.readInt( "Enter Third Set of USCIS Number:", 0, 999);
        category = UtilityBelt.readString("Enter Category:", 1,50);
        cardNum = UtilityBelt.readString("Enter Card Numbers:" , 1, 50);
        birthCountry = UtilityBelt.readString("Enter Birth Country:", 1, 50);
        termsAndConditions = UtilityBelt.readString("Enter Term and Conditions:",1,50);

        birthDay = UtilityBelt.readInt( "Enter Birth Day:", 1,31);
        birthMonth = UtilityBelt.readString("Enter Birth Month:", 1, 50);
        birthYear = UtilityBelt.readInt("Enter Birth Year:", 0, 9999);

        sex = UtilityBelt.readChar("Enter sex:","MFmf");
        //note single quotes

        validMonth = UtilityBelt.readInt("Enter Valid Month:",0,99);
        validDay = UtilityBelt.readInt( "Enter Valid Day:", 0, 99);
        validYear = UtilityBelt.readInt("Enter Valid Year:", 0000,9999);

        expireMonth = UtilityBelt.readInt("Enter Expired Month:",00,99);
        expireDay = UtilityBelt.readInt( "Enter Expired Day:", 0,99);
        expireYear = UtilityBelt.readInt("Enter Expired Year:", 0000,9999);

        //Strings to help clean up long printf's below
        uscisNum = String.format("%03d-%03d-%03d", uscisNum1, uscisNum2, uscisNum3);
        dateOfBirth = String.format("%02d %s %d", birthDay, birthMonth, birthYear);
        validDate = formateDate(validMonth, validDay, validYear);
        expireDate = formateDate(expireMonth, expireDay, expireYear);


        //INPUT + CALCULATION SECTION
        //N/A
        System.out.println(Main.formatCard(surname, givenName,
                category, cardNum, birthCountry,
                termsAndConditions, sex, uscisNum,
                dateOfBirth, validDate, expireDate));


    }

    public static String formatCard(String surname, String givenName,
                                    String category, String cardNum, String birthCountry,
                                    String termsAndConditions, char sex, String uscisNum,
                                    String dateOfBirth, String validDate, String expireDate) {
        String card;

        card = String.format("╔══════════════════════════════════════════════════════════════════════╗%n");
        card = String.format("║%35s%35s║%n", TITLE_USA, "");
        card = String.format("║%60s%10s║%n", TITLE_EAC, "");
        card = String.format("║%-25s%-45s║%n", "", LABEL_SURNAME);
        card = String.format("║%-25s%-45s║%n", "", surname);
        card = String.format("║%-25s%-45s║%n", ASCII_ART_0, LABEL_GIVEN_NAME);
        card = String.format("║%-25s%-45s║%n", ASCII_ART_1, givenName);
        card = String.format("║%-25s%-15s%-15s%-15s║%n", ASCII_ART_2, LABEL_USCIS_NUM, LABEL_CATEGORY, LABEL_CARD_NUM);
        card = String.format("║%-25s%-15s%-15s%-15s║%n", ASCII_ART_3, uscisNum, category, cardNum);
        card = String.format("║%-25s%-45s║%n", ASCII_ART_4, LABEL_BIRTH_COUNTRY);
        card = String.format("║%-25s%-45s║%n", ASCII_ART_5, birthCountry);
        card = String.format("║%-25s%-45s║%n", ASCII_ART_6, LABEL_TERMS_CONDITIONS);
        card = String.format("║%-25s%-45s║%n", ASCII_ART_7, termsAndConditions);
        card = String.format("║%-25s%-15s%-30s║%n", ASCII_ART_8, LABEL_BIRTH_DATE, LABEL_SEX);
        card = String.format("║%-25s%-15s%-30s║%n", ASCII_ART_9, dateOfBirth, sex);
        card = String.format("║%-25s%-15s%-30s║%n", "", LABEL_VALID_DATE, validDate);
        card = String.format("║%-25s%-15s%-30s║%n", "", LABEL_EXPIRE_DATE, expireDate);
        card = String.format("║%-25s%-45s║%n", ASCII_CREDIT, LABEL_REENTRY_DISCLAIMER);
        card = String.format("╚══════════════════════════════════════════════════════════════════════╝%n");

        return card;
    }

    public static String formateDate(int month, int day, int year){
        return String.format("%02d/%02d/%4d",month, day, year);
    }

}
