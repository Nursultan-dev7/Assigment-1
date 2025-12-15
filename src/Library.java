public class Library {
    private String libraryName;
    private String city;

    public Library(String libraryName, String city) {
        this.libraryName = libraryName;
        this.city = city;
    }

    public String getLibraryName() {
        return libraryName;
    }

    public void setLibraryName(String libraryName) {
        this.libraryName = libraryName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void showLibrary() {
        System.out.println("Library: " + libraryName + ", City: " + city);
    }
}
