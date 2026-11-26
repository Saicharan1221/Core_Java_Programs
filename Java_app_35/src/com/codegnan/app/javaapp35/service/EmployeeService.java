package com.codegnan.app.javaapp35.service;
import com.codegnan.app.javaapp35.entity.Employee;

import java.io.*;
import java.time.LocalDate;

import static java.lang.System.out;

public class EmployeeService {
    //private Employee[] employees=new Employee[10];
    private File file =new  File("C:\\company-data\\Company.txt");
    public boolean copyPaste(String fileToRead, String fileToWrite) {
        boolean isCopied = false;

        File fileToReadFrom = new File(fileToRead);
        File fileToWriteTo = new File(fileToWrite);

        // TRY-WITH-RESOURCES
        try (FileInputStream fis = new FileInputStream(fileToReadFrom);
             FileOutputStream fos = new FileOutputStream(fileToWriteTo)) {

            byte[] data = fis.readAllBytes();
            fos.write(data);

            isCopied = true;
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }

        return isCopied;
    }

    /*public boolean copyPaste(String fileToRead, String fileToWrite) {
        boolean isCopied = false;

        File fileToReadFrom = new File(fileToRead);
        File fileToWriteTo = new File(fileToWrite);

        FileInputStream fis = null;
        FileOutputStream fos = null;

        try {
            fis = new FileInputStream(fileToReadFrom);
            fos = new FileOutputStream(fileToWriteTo);

            byte[] data = fis.readAllBytes();
            fos.write(data);

            isCopied = true;
        } catch (IOException ioException) {
            ioException.printStackTrace();
        } finally {
            try {
                if (fos != null) {
                    fos.close();
                }

                if (fis != null) {
                    fis.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return isCopied;
    }*/

    public String readFile(String fileToRead) {
        String fileContent = "";

        File file = new File(fileToRead);

        try (FileInputStream fis = new FileInputStream(file)) {
            byte[] data = fis.readAllBytes();
            fileContent = new String(data);

            // BYTE-BY-BYTE READING
            /*int ascii = 0;
            do {
                ascii = fis.read();

                if (ascii != -1) {
                    char ch = (char) ascii;
                    fileContent += ch;
                }
            } while (ascii != -1);*/
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }

        return fileContent;
    }

    public String readFile2(String fileToRead) {
        String fileContent = "";

        FileReader fr = null;

        try {
            File file = new File(fileToRead);
            fr = new FileReader(file);

            char[] data = new char[10000];
            fr.read(data);
            fileContent = new String(data);

            // CHARACTER-BY-CHARACTER READING
            /*int ascii = 0;
            do {
                ascii = fr.read();

                if (ascii != -1) {
                    char ch = (char) ascii;
                    fileContent += ch;
                }
            } while (ascii != -1);*/
        } catch (IOException ioException) {
            ioException.printStackTrace();
        } finally {
            try {
                if (fr != null) {
                    fr.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return fileContent;
    }

    public boolean addEmployee(Employee employee) {
        boolean isAdded = false;

        int employeeId = employee.id();
        String name = employee.name();
        LocalDate dateOfJoining = employee.dateOfJoining();
        String employeeData = employeeId + "@" + name + "@" + dateOfJoining + "\n";
        byte[] data = employeeData.getBytes();

        FileOutputStream fos = null;

        try {
            fos = new FileOutputStream(file);

            fos.write(data);

            isAdded = true;
        } catch (IOException ioException) {
            ioException.printStackTrace();
        } finally {
            try {
                if (fos != null) {
                    fos.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return isAdded;
    }

    public boolean addEmployee2(Employee employee) {
        boolean isAdded = false;

        int employeeId = employee.id();
        String name = employee.name();
        LocalDate dateOfJoining = employee.dateOfJoining();
        String employeeData = employeeId + "@" + name + "@" + dateOfJoining + "\n";

        FileWriter fw = null;

        try {
            fw = new FileWriter(file);

            fw.write(employeeData);

            isAdded = true;
        } catch (IOException ioException) {
            ioException.printStackTrace();
        } finally {
            try {
                if (fw != null) {
                    fw.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return isAdded;
    }

    public boolean addEmployee3(Employee employee) {
        boolean isAdded = false;

        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            fos = new FileOutputStream(file);
            oos = new ObjectOutputStream(fos);

            oos.writeObject(employee);

            isAdded = true;
        } catch (IOException ioException) {
            ioException.printStackTrace();
        } finally {
            try {
                if (oos != null) {
                    oos.close();
                }

                if (fos != null) {
                    fos.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return isAdded;
    }

    public Employee readEmployee() {
        Employee employee = null;

        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = new FileInputStream(file);
            ois = new ObjectInputStream(fis);

            employee = (Employee) ois.readObject();
        } catch (IOException ioException) {
            ioException.printStackTrace();
        } catch (ClassNotFoundException classNotFoundException) {
            classNotFoundException.printStackTrace();
        } finally {
            try {
                if (ois != null) {
                    ois.close();
                }

                if (fis != null) {
                    fis.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return employee;
    }

    public Employee findEmployeeById(int employeeId) {
        Employee employee = null;

        FileInputStream fis = null;

        try {
            fis = new FileInputStream(file);

            byte[] contents = new byte[fis.available()];
            fis.read(contents);

            String textContext = new String(contents);
            String[] data = textContext.split("@");

            int empId = Integer.parseInt(data[0]);
            String name = data[1];
            LocalDate dateOfJoining = LocalDate.parse(data[2]);

            employee = new Employee(empId, name, dateOfJoining);
        } catch (IOException ioException) {
            ioException.printStackTrace();
        } finally {
            try {
                if (fis != null) {
                    fis.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return employee;
    }
}
