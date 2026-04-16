<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:import url="/common/base.jsp">
  <c:param name="title">
      得点管理システム
  </c:param>

  <c:param name="scripts"></c:param>

  <c:param name="content">
      <section class="me-4">

          <h2 class="h3 mb-3 fw-normal bg-secondary bg-opacity-10 py-2 px-4">
              学生情報変更
          </h2>

          <div class="px-4">
              <form action="StudentUpdate.action" method="post">

                  <!-- 学生番号（変更不可） -->
                  <div class="mb-3">
                      <label class="form-label">学生番号</label>
                      <input type="text" class="form-control" value="${student.no}" readonly>
                      <input type="hidden" name="no" value="${student.no}">
                  </div>

                  <!-- 氏名 -->
                  <div class="mb-3">
                      <label class="form-label">氏名</label>
                      <input type="text" class="form-control" name="name" value="${student.name}">
                      <div class="text-warning">${errors.get("name")}</div>
                  </div>

                  <!-- 入学年度 -->
                  <div class="mb-3">
                      <label class="form-label">入学年度</label>
                      <select class="form-select" name="entYear">
                          <c:forEach var="year" items="${ent_year_set}">
                              <option value="${year}" <c:if test="${year == student.entYear}">selected</c:if>>
                                  ${year}
                              </option>
                          </c:forEach>
                      </select>
                      <div class="text-warning">${errors.get("entYear")}</div>
                  </div>

                  <!-- クラス番号 -->
                  <div class="mb-3">
                      <label class="form-label">クラス</label>
                      <select class="form-select" name="classNum">
                          <c:forEach var="num" items="${class_num_set}">
                              <option value="${num}" <c:if test="${num == student.classNum}">selected</c:if>>
                                  ${num}
                              </option>
                          </c:forEach>
                      </select>
                      <div class="text-warning">${errors.get("classNum")}</div>
                  </div>

                  <!-- 在学フラグ -->
                  <div class="form-check mb-3">
                      <input class="form-check-input" type="checkbox" id="attend-check"
                             name="isAttend" value="t"
                             <c:if test="${student.isAttend()}">checked</c:if>>
                      <label class="form-check-label" for="attend-check">
                          在学中
                      </label>
                  </div>

                  <!-- ボタン -->
                  <div class="mt-4">
                      <button type="submit" class="btn btn-primary">変更</button>
                      <a href="StudentList.action" class="btn btn-secondary ms-2">戻る</a>
                  </div>

              </form>
          </div>

      </section>
  </c:param>
</c:import>