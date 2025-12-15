package com.restaurant.task;

import com.restaurant.mappers.DishInfoMapper;
import com.restaurant.mappers.UserInfoMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.nio.file.*;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@Slf4j
public class FileCleanupTask {

    @Autowired
    private DishInfoMapper dishInfoMapper;

    @Autowired
    private UserInfoMapper userInfoMapper;

    // 项目根目录下的文件夹
    private final Path DISH_IMAGE_DIR = Paths.get(System.getProperty("user.dir"), "file", "dishImage");
    private final Path AVATAR_DIR = Paths.get(System.getProperty("user.dir"), "file", "avatar");

    @Scheduled(cron = "0 0 1 * * ?") // 每天凌晨1点
    public void cleanupUnlinkedFiles() {
        log.info("开始清理未绑定的菜品图片和用户头像");

        // 从数据库获取所有绑定文件的相对路径
        List<String> dishPaths = dishInfoMapper.selectAllImagePaths();
        List<String> avatarPaths = userInfoMapper.selectAllAvatarPaths();

        // 提取文件名集合
        Set<String> validDishFiles = extractFileNames(dishPaths);
        Set<String> validAvatarFiles = extractFileNames(avatarPaths);

        // 清理目录
        cleanDir(DISH_IMAGE_DIR, validDishFiles, "菜品图片");
        cleanDir(AVATAR_DIR, validAvatarFiles, "用户头像");

        log.info("清理完成");
    }

    private Set<String> extractFileNames(List<String> paths) {
        if (paths == null || paths.isEmpty()) return Set.of();
        return paths.stream()
                .map(p -> {
                    int idx = p.lastIndexOf('/');
                    return idx >= 0 ? p.substring(idx + 1) : p;
                })
                .collect(Collectors.toSet());
    }

    private void cleanDir(Path dir, Set<String> validSet, String tag) {
        if (!Files.exists(dir) || !Files.isDirectory(dir)) {
            log.warn("{} 目录不存在: {}", tag, dir);
            return;
        }

        try (DirectoryStream<Path> ds = Files.newDirectoryStream(dir)) {
            for (Path p : ds) {
                if (Files.isRegularFile(p) && !validSet.contains(p.getFileName().toString())) {
                    try {
                        Files.delete(p);
                        log.info("删除未绑定 {}: {}", tag, p.getFileName());
                    } catch (Exception ex) {
                        log.warn("删除文件失败 {}: {}, {}", tag, p.getFileName(), ex.getMessage());
                    }
                }
            }
        } catch (Exception e) {
            log.error("清理目录 {} 出错: {}", dir, e.getMessage(), e);
        }
    }
}
