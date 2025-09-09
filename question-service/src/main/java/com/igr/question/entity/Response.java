package com.igr.question.entity;

import java.util.Objects;

//
//@Data
//@RequiredArgsConstructor
public class Response {
	private int id;
	private String response;

	public Response(int id, String response) {

		this.id = id;
		this.response = response;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getResponse() {
		return response;
	}

	public void setResponse(String response) {
		this.response = response;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, response);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Response other = (Response) obj;
		return id == other.id && Objects.equals(response, other.response);
	}

	public Response() {

	}

}
