public class printjobs {


        String jobID;
        String studentName;
        String documentName;
        int pages;

        public printjobs(String id, String name,
                        String document, int pages) {

            jobID = id;
            studentName = name;
            documentName = document;
            this.pages = pages;
        }

        public String toString() {

            return jobID + " | " + studentName
                    + " | " + documentName
                    + " | " + pages + " pages";
        }
    }

