package bean;

import java.io.Serializable;
import java.util.Map;

public class TestListStudent implements Serializable {
	/**
     * 入学年度：int
     */
    private int entYear;
    
    /**
     * 学校番号：String
     */
    private String studentNo;

    /**
     * 学校名：String
     */
    private String studentName;

    /**
     * 入学年度：int
     */
    private String classNum;

    /**
     * クラス番号：String
     */
    private Map<Integer, Integer> points;

    /**
     * ゲッター・セッター
     */
    public int getEntYear() {
        return entYear;
    }

    public void setEntYear(int entYear) {
        this.entYear = entYear;
    }

    public String getStudentNo() {
        return studentNo;
    }

    public void setStudentNo(String studentNo) {
        this.studentNo = studentNo;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getClassNum() {
    	return classNum;
    }

    public void setClassNum(String classNum) {
        this.classNum = classNum;
    }

    public Map<Integer, Integer> getPoints() {
        return points;
    }

    public void setPoints(Map<Integer, Integer> points) {
        this.points = points;
    }

    /**
     * 点数を追加する（1回目、2回目など）
     */
    public void putPoint(int key, int value) {
        this.points.put(key, value);
    }
}

