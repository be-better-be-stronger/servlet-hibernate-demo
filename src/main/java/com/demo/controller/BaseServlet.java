package com.demo.controller;

import java.io.IOException;

import com.demo.exception.BadRequestException;
import com.demo.exception.ConflictException;
import com.demo.exception.ForbiddenException;
import com.demo.exception.NotFoundException;
import com.demo.exception.StopRequestException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.http.HttpServletRequest;

public abstract class BaseServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    protected final void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            super.service(req, resp);

        } catch (StopRequestException ignore) {
            // Flow control: response đã được xử lý (sendError / redirect)
            return;

        } catch (BadRequestException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
            return;

        } catch (NotFoundException e) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;

        } catch (ConflictException e) {
			resp.sendError(HttpServletResponse.SC_CONFLICT);
			return;
		} catch (ForbiddenException e) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;

        } catch (Exception e) {
            // Lỗi hệ thống thật → PHẢI log
            e.printStackTrace(); // sau này thay bằng logger
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            return;
        }
    }
}

