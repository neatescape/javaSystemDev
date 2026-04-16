<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:import url="/common/base.jsp">

    <!-- タイトル -->
    <c:param name="title">
        成績登録
    </c:param>

    <!-- 追加スクリプト（今回はなし） -->
    <c:param name="scripts"></c:param>

    <!-- メインコンテンツ -->
    <c:param name="content">
        <section class="me-4">

            <h2 class="h3 mb-3 fw-normal bg-secondary bg-opacity-10 py-2 px-4">
                成績登録
            </h2>

            <!-- メッセージ表示 -->
            <c:if test="${not empty message}">
                <p style="height: 30px; text-align: center; background-color: #3cb371;">
                    ${message}
                </p>
            </c:if>

            <form action="TestRegistration.action" method="post" class="mt-3">

                <!-- 大学年度 -->
                <div class="mb-3">
                    <label class="form-label">大学年度</label>
                    <select name="academic_year" class="form-select">
                        <c:forEach var="y" items="${yearSet}">
                            <option value="${y}">${y}</option>
                        </c:forEach>
                    </select>
                </div>

                <!-- クラス -->
                <div class="mb-3">
                    <label class="form-label">クラス</label>
                    <select name="class_num" class="form-select">
                        <c:forEach var="c" items="${classNumSet}">
                            <option value="${c}">${c}</option>
                        </c:forEach>
                    </select>
                </div>

                <!-- 科目 -->
                <div class="mb-3">
                    <label class="form-label">科目</label>
                    <select name="subject_cd" class="form-select">
                        <c:forEach var="s" items="${subjectSet}">
                            <option value="${s.cd}">${s.name}</option>
                        </c:forEach>
                    </select>
                </div>

                <!-- 回数 -->
                <div class="mb-3">
                    <label class="form-label">回数</label>
                    <input type="number" name="times" min="1" value="1" class="form-control">
                </div>

                <!-- 登録ボタン -->
                <div class="mt-4">
                    <button type="submit" name="submit" value="regist" class="btn btn-primary">
                        登録
                    </button>
                </div>

            </form>

        </section>
    </c:param>

</c:import>