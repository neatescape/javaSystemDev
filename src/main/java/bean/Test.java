package bean;

import java.io.Serializable;

public class Test implements Serializable {

    private String schoolCd;      // 学校コード
    private int academicYear;     // 大学年度
    private int classNum;         // クラス番号
    private String subjectCd;     // 科目コード
    private int times;            // 回数（第1回、第2回…）
    private String testCd;        // テストID（主キー）
    
    public Test() {}

    public String getSchoolCd() {
        return schoolCd;
    }

    public void setSchoolCd(String schoolCd) {
        this.schoolCd = schoolCd;
    }

    public int getAcademicYear() {
        return academicYear;
    }

    public void setAcademicYear(int academicYear) {
        this.academicYear = academicYear;
    }

    public int getClassNum() {
        return classNum;
    }

    public void setClassNum(int classNum) {
        this.classNum = classNum;
    }

    public String getSubjectCd() {
        return subjectCd;
    }

    public void setSubjectCd(String subjectCd) {
        this.subjectCd = subjectCd;
    }

    public int getTimes() {
        return times;
    }

    public void setTimes(int times) {
        this.times = times;
    }

    public String getTestCd() {
        return testCd;
    }

    public void setTestCd(String testCd) {
        this.testCd = testCd;
    }
}