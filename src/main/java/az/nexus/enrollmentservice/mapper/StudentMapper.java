package az.nexus.enrollmentservice.mapper;

import az.nexus.enrollmentservice.dto.request.RegisterRequest;
import az.nexus.enrollmentservice.dto.response.StudentResponse;
import az.nexus.enrollmentservice.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StudentMapper {

    Student toEntity(RegisterRequest request);

    StudentResponse toResponse(Student student);
}