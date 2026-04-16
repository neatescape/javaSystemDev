package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Test;

public class TestDao extends Dao {

    // 1件取得
    public Test get(String testCd, School school) throws Exception {
        Test test = null;

        Connection con = getConnection();

        PreparedStatement st = con.prepareStatement(
            "SELECT * FROM test WHERE test_cd = ? AND school_cd = ?"
        );
        st.setString(1, testCd);
        st.setString(2, school.getCd());

        ResultSet rs = st.executeQuery();

        if (rs.next()) {
            test = new Test();
            test.setTestCd(rs.getString("test_cd"));
            test.setSchoolCd(rs.getString("school_cd"));
            test.setAcademicYear(rs.getInt("academic_year"));
            test.setClassNum(rs.getInt("class_num"));
            test.setSubjectCd(rs.getString("subject_cd"));
            test.setTimes(rs.getInt("times"));
        }

        st.close();
        con.close();

        return test;
    }

    // 条件検索
    public List<Test> filter(int academicYear, int classNum, String subjectCd, School school) throws Exception {
        List<Test> list = new ArrayList<>();

        Connection con = getConnection();

        PreparedStatement st = con.prepareStatement(
            "SELECT * FROM test WHERE academic_year = ? AND class_num = ? AND subject_cd = ? AND school_cd = ? ORDER BY times"
        );
        st.setInt(1, academicYear);
        st.setInt(2, classNum);
        st.setString(3, subjectCd);
        st.setString(4, school.getCd());

        ResultSet rs = st.executeQuery();

        while (rs.next()) {
            Test test = new Test();
            test.setTestCd(rs.getString("test_cd"));
            test.setSchoolCd(rs.getString("school_cd"));
            test.setAcademicYear(rs.getInt("academic_year"));
            test.setClassNum(rs.getInt("class_num"));
            test.setSubjectCd(rs.getString("subject_cd"));
            test.setTimes(rs.getInt("times"));
            list.add(test);
        }

        st.close();
        con.close();

        return list;
    }

    // 保存（INSERT or UPDATE）
    public boolean save(Test test) throws Exception {
        Connection con = getConnection();

        // 既存チェック
        PreparedStatement st = con.prepareStatement(
            "SELECT COUNT(*) FROM test WHERE test_cd = ? AND school_cd = ?"
        );
        st.setString(1, test.getTestCd());
        st.setString(2, test.getSchoolCd());

        ResultSet rs = st.executeQuery();
        rs.next();
        int count = rs.getInt(1);
        st.close();

        if (count == 0) {
            // INSERT
            st = con.prepareStatement(
                "INSERT INTO test(test_cd, school_cd, academic_year, class_num, subject_cd, times) VALUES (?, ?, ?, ?, ?, ?)"
            );
            st.setString(1, test.getTestCd());
            st.setString(2, test.getSchoolCd());
            st.setInt(3, test.getAcademicYear());
            st.setInt(4, test.getClassNum());
            st.setString(5, test.getSubjectCd());
            st.setInt(6, test.getTimes());
        } else {
            // UPDATE
            st = con.prepareStatement(
                "UPDATE test SET academic_year=?, class_num=?, subject_cd=?, times=? WHERE test_cd=? AND school_cd=?"
            );
            st.setInt(1, test.getAcademicYear());
            st.setInt(2, test.getClassNum());
            st.setString(3, test.getSubjectCd());
            st.setInt(4, test.getTimes());
            st.setString(5, test.getTestCd());
            st.setString(6, test.getSchoolCd());
        }

        int line = st.executeUpdate();
        st.close();
        con.close();

        return line > 0;
    }

    // 削除
    public boolean delete(Test test) throws Exception {
        Connection con = getConnection();

        PreparedStatement st = con.prepareStatement(
            "DELETE FROM test WHERE test_cd = ? AND school_cd = ?"
        );
        st.setString(1, test.getTestCd());
        st.setString(2, test.getSchoolCd());

        int line = st.executeUpdate();

        st.close();
        con.close();

        return line > 0;
    }
}