import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class Paths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose auto = poseFactory.of(58.8863, 9.1716, -90);
    private final Pose path1 = poseFactory.of(24.9309, 9.37, 180);
    private final Pose path1Control1 = poseFactory.of(52.2448, 30.3075, 0);
    private final Pose point2 = poseFactory.of(10, 9.377, 179.9731);
    private final Pose point3 = poseFactory.of(20, 9.37, 179.9599);
    private final Pose point4 = poseFactory.of(8.8892, 9.4756, 179.4556);
    private final Pose point5Start = poseFactory.of(8.8892, 9.4756, 180);
    private final Pose point5 = poseFactory.of(60.4262, 131.9864, 90);
    private final Pose point5Control1 = poseFactory.of(24.9987, 72.2163, 0);
    private final Pose point5Control2 = poseFactory.of(15.7008, 98.1415, 0);
    private final Pose point5Control3 = poseFactory.of(66.6149, 122.3692, 0);
    private final Pose point6Start = poseFactory.of(60.4262, 131.9864, 90);
    private final Pose point6 = poseFactory.of(46.8929, 121.4603, 90);
    private final Pose point6Control1 = poseFactory.of(59.4671, 114.9805, 0);
    private final Pose point6Control2 = poseFactory.of(48.0507, 118.3761, 0);
    private final Pose point7 = poseFactory.of(46.8544, 128.2627, 90.3246);
    private final Pose point8Start = poseFactory.of(46.8544, 128.2627, 90);
    private final Pose point8 = poseFactory.of(60.2042, 131.8602, 90);
    private final Pose point8Control1 = poseFactory.of(62.1595, 119.8232, 0);
    private final Pose point9Start = poseFactory.of(60.2042, 131.8602, 90);
    private final Pose point9 = poseFactory.of(9.6063, 114.3551, 90);
    private final Pose point9Control1 = poseFactory.of(59.5281, 101.6324, 0);
    private final Pose point9Control2 = poseFactory.of(15.5192, 141.5, 0);
    private final Pose point9Control3 = poseFactory.of(11.0141, 141.5, 0);

    public Path path1() {
        return Paths.curve(auto, path1Control1, path1).linear(auto, path1);
    }

    public Path path2() {
        return Paths.line(path1, point2).tangent();
    }

    public Path path3() {
        return Paths.line(point2, point3).reverseTangent();
    }

    public Path path4() {
        return Paths.line(point3, point4).tangent();
    }

    public Path path5() {
        return Paths.curve(point5Start, point5Control1, point5Control2, point5Control3, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.curve(point6Start, point6Control1, point6Control2, point6).linear(point6Start, point6);
    }

    public Path path7() {
        return Paths.line(point6, point7).tangent();
    }

    public Path path8() {
        return Paths.curve(point8Start, point8Control1, point8).linear(point8Start, point8);
    }

    public Path path9() {
        return Paths.curve(point9Start, point9Control1, point9Control2, point9Control3, point9).linear(point9Start, point9);
    }
}
