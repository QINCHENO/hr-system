package com.hrm.service.impl;

import com.hrm.entity.AttendanceInfo;
import com.hrm.mapper.AttendanceMapper;
import com.hrm.service.AttendanceService;
import com.hrm.util.IdGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AttendanceServiceImpl implements AttendanceService {
    
    @Autowired
    private AttendanceMapper attendanceMapper;
    
    @Override
    @Transactional
    public boolean recordAttendance(AttendanceInfo attendanceInfo) {
        try {
            // 生成考勤记录ID
            String attendanceId = IdGenerator.generateId("ATT");
            attendanceInfo.setAttendanceId(attendanceId);
            attendanceInfo.setCreateTime(new Date());
            
            // 检查是否已存在当天的记录
            int exists = attendanceMapper.exists(attendanceInfo.getArchiveId(), 
                attendanceInfo.getAttendanceDate().toString());
            if (exists > 0) {
                throw new RuntimeException("该员工当天已有考勤记录");
            }
            
            int result = attendanceMapper.insert(attendanceInfo);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("记录考勤失败: " + e.getMessage());
        }
    }
    
    @Override
    @Transactional
    public boolean batchRecordAttendance(List<AttendanceInfo> attendanceList) {
        try {
            for (AttendanceInfo attendance : attendanceList) {
                attendance.setAttendanceId(IdGenerator.generateId("ATT"));
                attendance.setCreateTime(new Date());
            }
            
            attendanceMapper.batchInsert(attendanceList);
            return true;
        } catch (Exception e) {
            throw new RuntimeException("批量记录考勤失败: " + e.getMessage());
        }
    }
    
    @Override
    @Transactional
    public boolean updateAttendance(AttendanceInfo attendanceInfo) {
        try {
            attendanceInfo.setUpdateTime(new Date());
            int result = attendanceMapper.update(attendanceInfo);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("更新考勤记录失败: " + e.getMessage());
        }
    }
    
    @Override
    @Transactional
    public boolean deleteAttendance(String attendanceId) {
        try {
            int result = attendanceMapper.delete(attendanceId);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("删除考勤记录失败: " + e.getMessage());
        }
    }
    
    @Override
    public List<AttendanceInfo> getEmployeeAttendance(String archiveId, String startDate, String endDate) {
        Map<String, Object> params = new HashMap<>();
        params.put("archiveId", archiveId);
        params.put("startDate", startDate);
        params.put("endDate", endDate);
        return attendanceMapper.selectByArchiveId(params);
    }
    
    @Override
    public List<AttendanceInfo> getDepartmentAttendance(String orgId, String date) {
        return attendanceMapper.selectByOrgIdAndDate(orgId, date);
    }
    
    @Override
    public Map<String, Object> getMonthlyStatistics(String month) {
        return attendanceMapper.selectMonthlyStatistics(month);
    }
    
    @Override
    public List<AttendanceInfo> getAbnormalAttendance(String startDate, String endDate) {
        Map<String, Object> params = new HashMap<>();
        params.put("startDate", startDate);
        params.put("endDate", endDate);
        return attendanceMapper.selectAbnormal(params);
    }
    
    @Override
    @Transactional
    public boolean importAttendanceData(List<Map<String, Object>> data) {
        try {
            // TODO: 实现数据导入逻辑
            return true;
        } catch (Exception e) {
            throw new RuntimeException("导入考勤数据失败: " + e.getMessage());
        }
    }
    
    @Override
    public Map<String, Object> calculateEmployeeMonthlyAttendance(String archiveId, String month) {
        return attendanceMapper.selectEmployeeMonthlyStats(archiveId, month);
    }
    
    @Override
    public Map<String, Object> getAttendanceStatistics(String startDate, String endDate) {
        // TODO: 实现考勤统计逻辑
        return new HashMap<>();
    }
}