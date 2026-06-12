package servlet.calculator;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/calculate")
public class CalculatorServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        String exp = req.getParameter("expression");

        Object result;

        try {

            if (exp.contains("+")) {

                String[] arr = exp.split("\\+");

                result = Double.parseDouble(arr[0])
                        + Double.parseDouble(arr[1]);

            } else if (exp.contains("-")) {

                String[] arr = exp.split("-");

                result = Double.parseDouble(arr[0])
                        - Double.parseDouble(arr[1]);

            } else if (exp.contains("*")) {

                String[] arr = exp.split("\\*");

                result = Double.parseDouble(arr[0])
                        * Double.parseDouble(arr[1]);

            } else if (exp.contains("/")) {

                String[] arr = exp.split("/");

                double n2 = Double.parseDouble(arr[1]);

                if (n2 == 0) {
                    result = "Cannot divide by zero";
                } else {
                    result = Double.parseDouble(arr[0]) / n2;
                }

            } else {
                result = "Invalid Expression";
            }

        } catch (Exception e) {
            result = "Invalid Input";
        }

        req.setAttribute("expression", exp);
        req.setAttribute("result", result);

        req.getRequestDispatcher("result.jsp")
                .forward(req, resp);
    }
}